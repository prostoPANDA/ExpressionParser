package expression.generic.types;

import java.math.BigInteger;
import expression.exceptions.DBZException;;

public class GenericBigInt implements GenericType<BigInteger> {
    @Override
    public BigInteger add(BigInteger a, BigInteger b) {
        return a.add(b);
    }

    @Override
    public BigInteger subtract(BigInteger a, BigInteger b) {
        return a.subtract(b);
    }

    @Override
    public BigInteger multiply(BigInteger a, BigInteger b) {
        return a.multiply(b);
    }

    @Override
    public BigInteger divide(BigInteger a, BigInteger b) {
        if (b.equals(new BigInteger("0"))) {
            throw new DBZException("Division by zero");
        }
        return a.divide(b);
    }

    @Override
    public BigInteger deny(BigInteger a) {
        return a.multiply(new BigInteger("-1"));
    }

    @Override
    public BigInteger min(BigInteger a, BigInteger b) {
        return a.min(b);
    }

    @Override
    public BigInteger max(BigInteger a, BigInteger b) {
        return a.max(b);
    }

    @Override
    public int count(BigInteger a) {
        return a.bitCount();
    }

    @Override
    public BigInteger getConst(Integer value) {
        return new BigInteger(String.valueOf(value));
    }
}
