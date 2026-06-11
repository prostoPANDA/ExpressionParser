package expression;

public class Min extends BinaryOperation {
    
    public Min(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "min");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        return leftExprValue < rightExprValue ? leftExprValue : rightExprValue;
    }

    @Override
    public int priority() {
        return -1;
    }

    @Override
    public boolean isOppositeClass() {
        return true;
    }
}
