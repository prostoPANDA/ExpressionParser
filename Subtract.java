package expression;

public class Subtract extends BinaryOperation {

    public Subtract(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "-");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        return leftExprValue - rightExprValue;
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public boolean isReverseOperation() {
        return true;
    }
}
