package expression.exceptions;

import expression.*;

public class CheckedNegate extends UnaryOperation {

    public CheckedNegate(Prioritized expr) {
        super(expr, "-");
    }

    @Override
    protected int proceed(int exprValue) {
        if (exprValue == Integer.MIN_VALUE) {
            throw new OverflowException("Overflow");
        }
        return -exprValue;
    }
}
