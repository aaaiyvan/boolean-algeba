package dev.aaiyvan.algrebra.bool;

import java.util.Objects;

/**
 * Представляет логическую операцию между двумя выражениями.
 */
public final class BooleanOperation implements BooleanExpression {

    /**
     * Левый операнд операции
     */
    private final BooleanExpression left;

    /**
     * Правый операнд операции
     */
    private final BooleanExpression right;

    /**
     * Тип логической операции
     */
    private final BooleanOperator operator;
    
    private BooleanOperation(BooleanExpression left,
                             BooleanExpression right,
                             BooleanOperator operator) {
        this.left = Objects.requireNonNull(left, "left");
        this.right = Objects.requireNonNull(right,  "right");
        this.operator = Objects.requireNonNull(operator,  "operator");
    }

    public static BooleanExpression not(BooleanExpression expr) {
        Objects.requireNonNull(expr, "expr");
        return new BooleanOperation(expr, BooleanConstant.TRUE, BooleanOperator.NOT);
    }
    
    public static BooleanExpression and(BooleanExpression left, BooleanExpression right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        return new BooleanOperation(left, right, BooleanOperator.AND);
    }
    
    public static BooleanExpression or(BooleanExpression left, BooleanExpression right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        return new BooleanOperation(left, right, BooleanOperator.OR);
    }
    
    public static BooleanExpression implies(BooleanExpression left, BooleanExpression right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        return new BooleanOperation(left, right, BooleanOperator.IMPLIES);
    }
    
    public static BooleanExpression xor(BooleanExpression left, BooleanExpression right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        return new BooleanOperation(left, right, BooleanOperator.XOR);
    }
    
    public static BooleanExpression equiv(BooleanExpression left, BooleanExpression right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        return new BooleanOperation(left, right, BooleanOperator.EQUIV);
    }
    
    @Override
    public BooleanExpression simplify() {
        return BooleanSimplifier.simplify(this);
    }

    @Override
    public BooleanExpression copy() {
        return new BooleanOperation(left.copy(), right.copy(), operator);
    }
    
    @Override
    public BooleanExpression not() {
        return not(this);
    }
    
    @Override
    public BooleanExpression and(BooleanExpression other) {
        return and(this, other);
    }
    
    @Override
    public BooleanExpression or(BooleanExpression other) {
        return or(this, other);
    }
    
    @Override
    public BooleanExpression implies(BooleanExpression other) {
        return implies(this, other);
    }
    
    @Override
    public BooleanExpression xor(BooleanExpression other) {
        return xor(this, other);
    }
    
    @Override
    public BooleanExpression equiv(BooleanExpression other) {
        return equiv(this, other);
    }
    
    public BooleanExpression getLeft() {
        return left;
    }
    
    public BooleanExpression getRight() {
        return right;
    }
    
    public BooleanOperator getOperator() {
        return operator;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BooleanOperation that)) return false;

        if (operator != that.operator) return false;

        if (operator == BooleanOperator.NOT) {
            return left.equals(that.left);
        }

        return (left.equals(that.left) && right.equals(that.right)) ||
                (operator.isCommutative() &&
                        left.equals(that.right) && right.equals(that.left));
    }

    @Override
    public int hashCode() {
        if (operator == BooleanOperator.NOT) {
            return Objects.hash(operator, left);
        }

        int leftHash = left.hashCode();
        int rightHash = right.hashCode();

        if (operator.isCommutative() && leftHash > rightHash) {
            int temp = leftHash;
            leftHash = rightHash;
            rightHash = temp;
        }

        return Objects.hash(operator, leftHash, rightHash);
    }
    
    @Override
    public String toString() {
        return operator.format(left.toString(), right.toString());
    }

    @Override
    public void print() {
        System.out.println(this);
    }
}