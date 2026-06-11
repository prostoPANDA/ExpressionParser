package expression.exceptions;

import expression.*;

public class CheckedDivide extends BinaryOperation {

    public CheckedDivide(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "/");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        if (rightExprValue == 0) {
            throw new DBZException("Division by zero: " + leftExprValue + " / " + rightExprValue);
        }
        if (leftExprValue == Integer.MIN_VALUE && rightExprValue == -1) {
            throw new OverflowException("Overflow: " + leftExprValue + " / " + rightExprValue);
        }
        return leftExprValue / rightExprValue;
    }
    
    @Override
    public int priority() {
        return 4;
    }

    @Override
    public boolean isReverseOperation() {
        return true;
    }

    @Override
    public boolean rightBrackets() {
        return true;
    }
}