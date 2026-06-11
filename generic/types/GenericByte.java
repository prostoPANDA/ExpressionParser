package expression.generic.types;

import expression.exceptions.DBZException;

public class GenericByte implements GenericType<Byte> {
    @Override
    public Byte add(Byte a, Byte b) {
        return (byte) (a + b);
    }

    @Override
    public Byte subtract(Byte a, Byte b) {
        return (byte) (a - b);
    }

    @Override
    public Byte multiply(Byte a, Byte b) {
        return (byte) (a * b);
    }

    @Override
    public Byte divide(Byte a, Byte b) {
        if (b == 0) {
            throw new DBZException("Division by zero");
        }
        return (byte) (a / b);
    }

    @Override
    public Byte deny(Byte a) {
        return (byte) -a;
    }

    @Override
    public Byte min(Byte a, Byte b) {
        return a > b ? b : a;
    }

    @Override
    public Byte max(Byte a, Byte b) {
        return a > b ? a : b;
    }

    @Override
    public int count(Byte a) {
        int bits = 0;
        for (int i = 0; i < 8; i++) {
            if ((a & (1 << i)) != 0) {
                bits++;
            }
        }
        return bits;
    }

    @Override
    public Byte getConst(Integer value) {
        return value.byteValue();
    }
}
