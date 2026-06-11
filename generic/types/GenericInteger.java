package expression.generic.types;

import expression.exceptions.DBZException;
import expression.exceptions.OverflowException;

public class GenericInteger implements GenericType<Integer> {

    private final boolean throwException;

    public GenericInteger(boolean throwException) {
        this.throwException = throwException;
    }

    @Override
    public Integer add(Integer a, Integer b) {
        if ((a > 0 && b > 0 && a > Integer.MAX_VALUE - b || 
            a < 0 && b < 0 && a < Integer.MIN_VALUE - b) && throwException) {
                throw new OverflowException("Overflow: " + a + " + " + b);
        }
        return a + b;
    }

    @Override
    public Integer subtract(Integer a, Integer b) {
        if ((a >= 0 && b < 0 && a > Integer.MAX_VALUE + b || 
            a < 0 && b > 0 && a < Integer.MIN_VALUE + b) && throwException) {
                throw new OverflowException("Overflow: " + a + " - " + b);
        }
        return a - b;
    }

    @Override
    public Integer multiply(Integer a, Integer b) {
        if ((a > 0 && b > 0 && a > Integer.MAX_VALUE / b || 
            a < 0 && b < 0 && a < Integer.MAX_VALUE / b || 
            a > 0 && b < 0 && b < Integer.MIN_VALUE / a || 
            a < 0 && b > 0 && a < Integer.MIN_VALUE / b) && throwException) {
                throw new OverflowException("Overflow: " + a + " * " + b);
        }
        return a * b;
    }

    @Override
    public Integer divide(Integer a, Integer b) {
        if (b == 0) {
            throw new DBZException("Division by zero");
        }
        if (a == Integer.MIN_VALUE && b == -1 && throwException) {
            throw new OverflowException("Overflow: " + a + " / " + b);
        }
        return a / b;
    }

    @Override
    public Integer deny(Integer a) {
        if (a == Integer.MIN_VALUE && throwException) {
            throw new OverflowException("Overflow");
        }
        return -a;
    }

    @Override
    public Integer min(Integer a, Integer b) {
        return Integer.min(a, b);
    }

    @Override
    public Integer max(Integer a, Integer b) {
        return Integer.max(a, b);
    }

    @Override
    public int count(Integer a) {
        return Integer.bitCount(a);
    }

    @Override
    public Integer getConst(Integer value) {
        return value;
    }
}
