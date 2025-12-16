package dev.aaiyvan.algrebra.bool;

public class Main {
    public static void main(String[] args) {

        BooleanVariable a = BooleanVariable.fromName("A");
        BooleanVariable b = BooleanVariable.fromName("B");
        BooleanVariable c = BooleanVariable.fromName("C");

        BooleanExpression firstExpression = BooleanExpressionBuilder.fromVariable(a)
                .and(b.not())
                .and(a.not())
                .and(b)
                .or(b)
                .buildSimplified();
        firstExpression.print();

        BooleanExpression secondExpression = BooleanExpressionBuilder.fromVariable(a)
                .or(
                        BooleanExpressionBuilder.fromVariable(a)
                                .and(b)
                                .build()
                )
                .or(
                        BooleanExpressionBuilder.fromVariable(a)
                                .and(c)
                                .build()
                )
                .buildSimplified();
        secondExpression.print();


        BooleanExpression thirdExpression = BooleanExpressionBuilder.fromVariable(a)
                .and(b.not())
                .or(
                        BooleanExpressionBuilder.fromVariable(a)
                                .not()
                                .and(b)
                                .build()
                )
                .xor(a)
                .or(
                        BooleanExpressionBuilder.fromVariable(a)
                                .not()
                                .and(c)
                                .equiv(a)
                                .build()
                )
                .xor(c)
                .implies(b)
                .build();
        thirdExpression.print();

        BooleanExpression fourthExpression = BooleanExpressionBuilder.fromVariable(a)
                .and(b)
                .not()
                .buildSimplified();
        fourthExpression.print();

        BooleanExpression fifthExpression = BooleanExpressionBuilder.fromVariable(a)
                .not()
                .or(b.not())
                .buildSimplified();
        fifthExpression.print();

        System.out.println(fourthExpression.equals(fifthExpression));
    }
}