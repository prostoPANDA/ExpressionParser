package expression;

public class Divide extends BinaryOperation {

    public Divide(Prioritized leftExpr, Prioritized rightExpr) {
        super(leftExpr, rightExpr, "/");
    }

    @Override
    protected int proceed(int leftExprValue, int rightExprValue) {
        return leftExprValue / rightExprValue;
    }
    
    @Override
    public int priority() {
        return 4;
    }

    @Override
    public boolean isReverseOperation() {
        return true;
    }

    @Override
    public boolean rightBrackets() {
        return true;
    }
}