package expression;

public class Multiply extends BinaryOperation {
    
    public Multiply(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "*");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        return leftExprValue * rightExprValue;
    }

    @Override
    public int priority() {
        return 4;
    }
}
