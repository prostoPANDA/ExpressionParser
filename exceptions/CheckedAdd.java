package expression.exceptions;

import expression.*;

public class CheckedAdd extends BinaryOperation {
    
    public CheckedAdd(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "+");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        if (leftExprValue > 0 && rightExprValue > 0 && leftExprValue > Integer.MAX_VALUE - rightExprValue || 
            leftExprValue < 0 && rightExprValue < 0 && leftExprValue < Integer.MIN_VALUE - rightExprValue) {
                throw new OverflowException("Overflow: " + leftExprValue + " + " + rightExprValue);
        }
        return leftExprValue + rightExprValue;
    }


    @Override
    public int priority() {
        return 3;
    }
}
