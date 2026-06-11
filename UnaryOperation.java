package expression;

import java.util.List;

public abstract class UnaryOperation implements Prioritized {

    protected final Prioritized expr;
    protected final String operation;
    private static final int prime = 4447;

    public UnaryOperation(Prioritized expr, final String operation) {
        this.expr = expr;
        this.operation = operation;
    }

    protected abstract int proceed(int exprValue);

    @Override
    public int evaluate(int x) {
        return proceed(expr.evaluate(x));
    }

    @Override
    public int evaluate(int x, int y, int z){
        return proceed(expr.evaluate(x, y, z));
    }

    @Override
    public int evaluate(List <Integer> order) {
        return proceed(expr.evaluate(order));
    }

    public boolean isLeaf() {
        return true;
    }

    @Override
    public boolean equals(Object another) {
        if (another == null || another.getClass() != this.getClass()) {
            return false;
        }
        UnaryOperation other = (UnaryOperation) another;
        return expr.equals(other.expr);
    }

    @Override
    public String toString() {
        return operation + '(' + expr.toString() + ')';
    }

    @Override
    public String toMiniString() {
        if (expr instanceof BinaryOperation) {
            return operation + '(' + expr.toMiniString() + ')';
        }
        return operation + ' ' + expr.toMiniString();
    }

    @Override 
    public int hashCode() {
        return expr.hashCode() + prime * operation.hashCode();
    }
}
