package expression.generic.types;

public class GenericDouble implements GenericType<Double> {
    @Override
    public Double add(Double a, Double b) {
        return a + b;
    }

    @Override
    public Double subtract(Double a, Double b) {
        return a - b;
    }

    @Override
    public Double multiply(Double a, Double b) {
        return a * b;
    }

    @Override
    public Double divide(Double a, Double b) {
        return a / b;
    }

    @Override
    public Double deny(Double a) {
        return -a;
    }

    @Override
    public Double min(Double a, Double b) {
        return Double.min(a, b);
    }

    @Override
    public Double max(Double a, Double b) {
        return Double.max(a, b);
    }

    @Override
    public int count(Double a) {
        return Long.bitCount(Double.doubleToLongBits(a));
    }

    @Override
    public Double getConst(Integer value) {
        return (double) value;
    }
}
