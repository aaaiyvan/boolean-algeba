package dev.aaiyvan.algrebra.bool;

import java.util.Objects;

/**
 * Перечисление логических операторов.
 */
public enum BooleanOperator {

    /**
     * Отрицание (NOT)
     */
    NOT("¬", false),

    /**
     * Конъюнкция (AND)
     */
    AND("∧", true),

    /**
     * Дизъюнкция (OR)
     */
    OR("∨", true),

    /**
     *  Импликация (IMPLIES)
     */
    IMPLIES("→", false),

    /**
     * Исключающее ИЛИ (XOR)
     */
    XOR("⊕", true),

    /**
     * Эквивалентность (EQUIV)
     */
    EQUIV("↔", true);

    private final String symbol;
    private final boolean commutative;

    BooleanOperator(String symbol, boolean commutative) {
        Objects.requireNonNull(symbol, "symbol");
        this.symbol = symbol;
        this.commutative = commutative;
    }

    public boolean isCommutative() {
        return commutative;
    }
        
    public String format(String left, String right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        return switch (this) {
            case NOT -> symbol + left;
            case AND, OR, IMPLIES, XOR, EQUIV -> "(" + left + " " + symbol + " " + right + ")";
        };
    }
        
    public String getSymbol() {
            return symbol;
        }
}