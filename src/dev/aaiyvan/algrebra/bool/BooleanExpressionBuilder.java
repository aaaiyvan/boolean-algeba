package dev.aaiyvan.algrebra.bool;

import java.util.Objects;

/**
 * Builder для создания логических выражений.
 */
public final class BooleanExpressionBuilder {

    /**
     * Текущее выражение
     */
    private BooleanExpression current;
    
    private BooleanExpressionBuilder(BooleanExpression initial) {
        this.current = Objects.requireNonNull(initial, "initial");
    }

    public static BooleanExpressionBuilder from(BooleanExpression expression) {
        Objects.requireNonNull(expression, "expression");
        return new BooleanExpressionBuilder(expression);
    }

    public static BooleanExpressionBuilder fromConstant(BooleanConstant constant) {
        Objects.requireNonNull(constant, "constant");
        return new BooleanExpressionBuilder(constant);
    }

    public static BooleanExpressionBuilder fromVariable(BooleanVariable variable) {
        Objects.requireNonNull(variable, "variable");
        return new BooleanExpressionBuilder(variable);
    }

    public static BooleanExpressionBuilder trueConstant() {
        return new BooleanExpressionBuilder(BooleanConstant.TRUE);
    }

    public static BooleanExpressionBuilder falseConstant() {
        return new BooleanExpressionBuilder(BooleanConstant.FALSE);
    }

    public BooleanExpressionBuilder not() {
        current = BooleanOperation.not(current);
        return this;
    }

    public BooleanExpressionBuilder and(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        current = BooleanOperation.and(current, other);
        return this;
    }

    public BooleanExpressionBuilder or(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        current = BooleanOperation.or(current, other);
        return this;
    }

    public BooleanExpressionBuilder implies(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        current = BooleanOperation.implies(current, other);
        return this;
    }

    public BooleanExpressionBuilder xor(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        current = BooleanOperation.xor(current, other);
        return this;
    }

    public BooleanExpressionBuilder equiv(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        current = BooleanOperation.equiv(current, other);
        return this;
    }

    public BooleanExpressionBuilder and(BooleanExpressionBuilder other) {
        Objects.requireNonNull(other, "other");
        return and(other.build());
    }

    public BooleanExpressionBuilder or(BooleanExpressionBuilder other) {
        Objects.requireNonNull(other, "other");
        return or(other.build());
    }

    public BooleanExpressionBuilder implies(BooleanExpressionBuilder other) {
        Objects.requireNonNull(other, "other");
        return implies(other.build());
    }

    public BooleanExpressionBuilder xor(BooleanExpressionBuilder other) {
        Objects.requireNonNull(other, "other");
        return xor(other.build());
    }

    public BooleanExpressionBuilder equiv(BooleanExpressionBuilder other) {
        Objects.requireNonNull(other, "other");
        return equiv(other.build());
    }

    public BooleanExpression build() {
        return current;
    }

    public BooleanExpression buildSimplified() {
        return current.simplify();
    }
}