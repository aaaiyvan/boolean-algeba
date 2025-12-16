package dev.aaiyvan.algrebra.bool;

import java.util.Objects;

/**
 * Представляет логическую переменную.
 */
public final class BooleanVariable implements BooleanExpression {

    /**
     * Наименование переменной
     */
    private final String name;

    private BooleanVariable(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public static BooleanVariable fromName(String name) {
        Objects.requireNonNull(name, "name");
        return new BooleanVariable(name);
    }
    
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
        return BooleanOperation.not(this);
    }
    
    @Override
    public BooleanExpression and(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return BooleanOperation.and(this, other);
    }
    
    @Override
    public BooleanExpression or(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return BooleanOperation.or(this, other);
    }
    
    @Override
    public BooleanExpression implies(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return BooleanOperation.implies(this, other);
    }
    
    @Override
    public BooleanExpression xor(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return BooleanOperation.xor(this, other);
    }
    
    @Override
    public BooleanExpression equiv(BooleanExpression other) {
        Objects.requireNonNull(other, "other");
        return BooleanOperation.equiv(this, other);
    }
    
    public String getName() {
        return name;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BooleanVariable that)) return false;
        return name.equals(that.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode();
    }
    
    @Override
    public String toString() {
        return name;
    }

    @Override
    public void print() {
        System.out.println(this);
    }
}