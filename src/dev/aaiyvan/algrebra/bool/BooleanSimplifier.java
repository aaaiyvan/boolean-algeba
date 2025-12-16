package dev.aaiyvan.algrebra.bool;

import java.util.Objects;

/**
 * Класс для упрощения логических выражений
 */
public final class BooleanSimplifier {

    private BooleanSimplifier() {
    }

    public static BooleanExpression simplify(BooleanExpression expr) {
        Objects.requireNonNull(expr, "expr");
        return simplifyWithDepth(expr, 0, 20);
    }

    private static BooleanExpression simplifyWithDepth(BooleanExpression expr, int depth, int maxDepth) {
        if (depth > maxDepth) {
            return expr;
        }

        BooleanExpression simplified = applySimplificationRules(expr);

        if (simplified.equals(expr)) {
            return simplified;
        }

        return simplifyWithDepth(simplified, depth + 1, maxDepth);
    }

    private static BooleanExpression applySimplificationRules(BooleanExpression expr) {
        return switch (expr) {
            case BooleanConstant constant -> constant;
            case BooleanVariable variable -> variable;
            case BooleanOperation operation -> simplifyOperation(operation);
            default -> expr;
        };
    }

    private static BooleanExpression simplifyOperation(BooleanOperation operation) {
        BooleanExpression left = simplify(operation.getLeft());
        BooleanExpression right = simplify(operation.getRight());
        BooleanOperator operator = operation.getOperator();

        return switch (operator) {
            case NOT -> simplifyNot(left);
            case AND -> simplifyAnd(left, right);
            case OR -> simplifyOr(left, right);
            case IMPLIES -> simplifyImplies(left, right);
            case XOR -> simplifyXor(left, right);
            case EQUIV -> simplifyEquiv(left, right);
        };
    }

    private static BooleanExpression simplifyNot(BooleanExpression expr) {
        if (expr instanceof BooleanOperation notExpr &&
                notExpr.getOperator() == BooleanOperator.NOT) {
            return notExpr.getLeft();
        }

        if (expr instanceof BooleanConstant constant) {
            return constant.not();
        }

        if (expr instanceof BooleanOperation op) {
            return switch (op.getOperator()) {
                case AND ->
                        createOr(applySimpleNot(op.getLeft()), applySimpleNot(op.getRight()));
                case OR ->
                        createAnd(applySimpleNot(op.getLeft()), applySimpleNot(op.getRight()));
                default -> BooleanOperation.not(expr);
            };
        }

        return BooleanOperation.not(expr);
    }

    private static BooleanExpression applySimpleNot(BooleanExpression expr) {
        return BooleanOperation.not(expr);
    }

    private static BooleanExpression simplifyAnd(BooleanExpression left, BooleanExpression right) {
        if (isFalse(left) || isFalse(right)) {
            return BooleanConstant.FALSE;
        }

        if (isTrue(left)) {
            return right;
        }

        if (isTrue(right)) {
            return left;
        }

        if (left.equals(right)) {
            return left;
        }

        if (isComplement(left, right)) {
            return BooleanConstant.FALSE;
        }

        if (right instanceof BooleanOperation orOp && orOp.getOperator() == BooleanOperator.OR) {
            if (orOp.getLeft().equals(left) || orOp.getRight().equals(left)) {
                return left;
            }
        }

        if (left instanceof BooleanOperation orOp && orOp.getOperator() == BooleanOperator.OR) {
            if (orOp.getLeft().equals(right) || orOp.getRight().equals(right)) {
                return right;
            }
        }

        BooleanExpression canonical = canonicalizeAnd(left, right);
        BooleanOperation operation = (BooleanOperation) canonical;

        return BooleanOperation.and(operation.getLeft(), operation.getRight());
    }

    private static BooleanExpression simplifyOr(BooleanExpression left, BooleanExpression right) {
        if (isTrue(left) || isTrue(right)) {
            return BooleanConstant.TRUE;
        }

        if (isFalse(left)) {
            return right;
        }

        if (isFalse(right)) {
            return left;
        }

        if (left.equals(right)) {
            return left;
        }

        if (isComplement(left, right)) {
            return BooleanConstant.TRUE;
        }

        if (right instanceof BooleanOperation andOp && andOp.getOperator() == BooleanOperator.AND) {
            if (andOp.getLeft().equals(left) || andOp.getRight().equals(left)) {
                return left;
            }
        }

        if (left instanceof BooleanOperation andOp && andOp.getOperator() == BooleanOperator.AND) {
            if (andOp.getLeft().equals(right) || andOp.getRight().equals(right)) {
                return right;
            }
        }

        BooleanExpression canonical = canonicalizeOr(left, right);
        BooleanOperation operation = (BooleanOperation) canonical;

        return BooleanOperation.or(operation.getLeft(), operation.getRight());
    }

    private static BooleanExpression simplifyImplies(BooleanExpression left, BooleanExpression right) {
        if (isTrue(right)) {
            return BooleanConstant.TRUE;
        }

        if (isFalse(left)) {
            return BooleanConstant.TRUE;
        }

        if (isTrue(left)) {
            return right;
        }

        if (left.equals(right)) {
            return BooleanConstant.TRUE;
        }

        if (isFalse(right)) {
            return BooleanOperation.not(left);
        }

        return createOr(BooleanOperation.not(left), right);
    }

    private static BooleanExpression simplifyXor(BooleanExpression left, BooleanExpression right) {
        if (isFalse(right)) return left;

        if (isTrue(right)) return BooleanOperation.not(left);

        if (isFalse(left)) return right;

        if (isTrue(left)) return BooleanOperation.not(right);

        if (left.equals(right)) return BooleanConstant.FALSE;

        if (isComplement(left, right)) return BooleanConstant.TRUE;
        return createOr(
                createAnd(left, BooleanOperation.not(right)),
                createAnd(BooleanOperation.not(left), right)
        );
    }

    private static BooleanExpression simplifyEquiv(BooleanExpression left, BooleanExpression right) {
        if (isTrue(right)) {
            return left;
        }

        if (isFalse(right)) {
            return BooleanOperation.not(left);
        }

        if (isTrue(left)) {
            return right;
        }

        if (isFalse(left)) {
            return BooleanOperation.not(right);
        }

        if (left.equals(right)) {
            return BooleanConstant.TRUE;
        }

        if (isComplement(left, right)) {
            return BooleanConstant.FALSE;
        }

        return createAnd(
                createOr(BooleanOperation.not(left), right),
                createOr(BooleanOperation.not(right), left)
        );
    }

    private static BooleanExpression createAnd(BooleanExpression left, BooleanExpression right) {
        return simplify(BooleanOperation.and(left, right));
    }

    private static BooleanExpression createOr(BooleanExpression left, BooleanExpression right) {
        return simplify(BooleanOperation.or(left, right));
    }

    private static boolean isTrue(BooleanExpression expr) {
        return expr instanceof BooleanConstant constant && constant.getValue();
    }

    private static boolean isFalse(BooleanExpression expr) {
        return expr instanceof BooleanConstant constant && !constant.getValue();
    }

    private static boolean isComplement(BooleanExpression a, BooleanExpression b) {
        if (a instanceof BooleanOperation notA && notA.getOperator() == BooleanOperator.NOT) {
            return notA.getLeft().equals(b);
        }

        if (b instanceof BooleanOperation notB && notB.getOperator() == BooleanOperator.NOT) {
            return notB.getLeft().equals(a);
        }
        return false;
    }

    private static BooleanExpression canonicalizeAnd(BooleanExpression left, BooleanExpression right) {
        if (left instanceof BooleanConstant && !(right instanceof BooleanConstant)) {
            return BooleanOperation.and(left, right);
        }

        if (right instanceof BooleanConstant && !(left instanceof BooleanConstant)) {
            return BooleanOperation.and(right, left);
        }

        if (left instanceof BooleanVariable && right instanceof BooleanOperation) {
            return BooleanOperation.and(left, right);
        }

        if (right instanceof BooleanVariable && left instanceof BooleanOperation) {
            return BooleanOperation.and(right, left);
        }

        if (left instanceof BooleanVariable leftVar && right instanceof BooleanVariable rightVar) {
            if (leftVar.getName().compareTo(rightVar.getName()) > 0) {
                return BooleanOperation.and(right, left);
            }
        }

        if (left.getClass() == right.getClass()) {
            if (left.toString().compareTo(right.toString()) > 0) {
                return BooleanOperation.and(right, left);
            }
        }

        return BooleanOperation.and(left, right);
    }

    private static BooleanExpression canonicalizeOr(BooleanExpression left, BooleanExpression right) {
        if (isFalse(left) && !isFalse(right)) {
            return BooleanOperation.or(left, right);
        }
        if (isFalse(right) && !isFalse(left)) {
            return BooleanOperation.or(right, left);
        }

        if (isTrue(left) && !isTrue(right)) {
            return BooleanOperation.or(left, right);
        }

        if (isTrue(right) && !isTrue(left)) {
            return BooleanOperation.or(right, left);
        }

        BooleanExpression canonicalized = canonicalizeAnd(left, right);
        if (canonicalized instanceof BooleanOperation op) {
            return BooleanOperation.or(op.getLeft(), op.getRight());
        }

        return BooleanOperation.or(left, right);
    }
}