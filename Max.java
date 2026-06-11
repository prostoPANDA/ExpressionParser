package expression;

public class Max extends BinaryOperation {
    
    public Max(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "max");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        return leftExprValue > rightExprValue ? leftExprValue : rightExprValue;
    }

    @Override
    public int priority() {
        return -1;
    }
}
