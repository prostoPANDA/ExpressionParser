package expression;

public class UnaryMinus extends UnaryOperation {

    public UnaryMinus(Prioritized expr) {
        super(expr, "-");
    }

    @Override
    protected int proceed(int exprValue) {
        return -1 * exprValue;
    }
}
