package expression.exceptions;

import expression.*;

public class CheckedMultiply extends BinaryOperation {
    
    public CheckedMultiply(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "*");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        if (leftExprValue > 0 && rightExprValue > 0 && leftExprValue > Integer.MAX_VALUE / rightExprValue || 
            leftExprValue < 0 && rightExprValue < 0 && leftExprValue < Integer.MAX_VALUE / rightExprValue || 
            leftExprValue > 0 && rightExprValue < 0 && rightExprValue < Integer.MIN_VALUE / leftExprValue || 
            leftExprValue < 0 && rightExprValue > 0 && leftExprValue < Integer.MIN_VALUE / rightExprValue) {
                throw new OverflowException("Overflow: " + leftExprValue + " * " + rightExprValue);
        }
        return leftExprValue * rightExprValue;
    }

    @Override
    public int priority() {
        return 4;
    }
}
