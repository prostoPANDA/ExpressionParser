package expression;

public class Add extends BinaryOperation {
    
    public Add(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "+");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        return leftExprValue + rightExprValue;
    }


    @Override
    public int priority() {
        return 3;
    }
}
