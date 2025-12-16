package dev.aaiyvan.algrebra.bool;

import java.util.Objects;

/**
 * Класс, представляющий логическую константу (истину или ложь).
 */
public final class BooleanConstant implements BooleanExpression {

    /**
     * Значение константы
     */
    private final boolean value;
    
    private BooleanConstant(boolean value) {
        this.value = value;
    }
    
    public static BooleanConstant fromValue(boolean value) {
        return value ? TRUE : FALSE;
    }
    
    public static final BooleanConstant TRUE = new BooleanConstant(true);
    public static final BooleanConstant FALSE = new BooleanConstant(false);
    
    @Override
    public BooleanExpression simplify() {
        return this;
    }
    
    @Override
    public BooleanExpression copy() {
        return this;
    }
    
    @Override
    public BooleanExpression not() {
        return fromValue(!value);
    }
    
    @Override
    public BooleanExpression and(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        if (!value) return FALSE;
        return other;
    }
    
    @Override
    public BooleanExpression or(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        if (value) return TRUE;
        return other;
    }
    
    @Override
    public BooleanExpression implies(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return value ? other : TRUE;
    }
    
    @Override
    public BooleanExpression xor(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return value ? other.not() : other;
    }
    
    @Override
    public BooleanExpression equiv(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return value ? other : other.not();
    }

    public boolean getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BooleanConstant that)) return false;
        return value == that.value;
    }
    
    @Override
    public int hashCode() {
        return Boolean.hashCode(value);
    }
    
    @Override
    public String toString() {
        return Boolean.toString(value);
    }

    @Override
    public void print() {
        System.out.println(this);
    }
}