package expression;

import java.util.List;

public abstract class BinaryOperation implements TreeNode {
    
    protected Prioritized leftExpr;
    protected Prioritized rightExpr;
    protected final String operation;
    protected static final int prime = 5077;

    public BinaryOperation(Prioritized leftExpr, Prioritized rightExpr, final String operation) {
        this.leftExpr = leftExpr;
        this.rightExpr = rightExpr;
        this.operation = operation;
    }

    abstract protected int proceed(int leftExprValue, int rightExprValue);

    @Override
    public int evaluate(int x) {
        return proceed(leftExpr.evaluate(x), rightExpr.evaluate(x));
    }

    @Override
    public int evaluate(int x, int y, int z){
        return proceed(leftExpr.evaluate(x, y, z), rightExpr.evaluate(x, y, z));
    }

    @Override
    public int evaluate(List <Integer> order) {
        return proceed(leftExpr.evaluate(order), rightExpr.evaluate(order));
    }

    @Override
    public boolean equals(Object another) {
        if (another == null || another.getClass() != this.getClass()) {
            return false;
        }
        BinaryOperation other = (BinaryOperation) another;
        return leftExpr.equals(other.leftExpr) && rightExpr.equals(other.rightExpr);
    }

    @Override
    public String toString() {
        return '(' + leftExpr.toString() + ' ' + operation + ' ' + rightExpr.toString() + ')';
    }

    public boolean isReverseOperation() {
        return false;
    }

    public boolean rightBrackets() {
        return false;
    }

    public boolean isLeaf() {
        return false;
    }

    public boolean isOppositeClass() {
        return false;
    }

    @Override
    public String toMiniString() {
        String leftPart = leftExpr.toMiniString();
        if (!leftExpr.isLeaf() && ((TreeNode) leftExpr).priority() < priority()) {
            leftPart = '(' + leftPart + ')';
        }

        String rightPart = rightExpr.toMiniString();
        if (!rightExpr.isLeaf()){
            TreeNode other = (TreeNode) rightExpr;
            if (priority() > other.priority() || priority() == other.priority() && 
                (other.rightBrackets() || isReverseOperation() || isOppositeClass() != other.isOppositeClass())) {
                rightPart = '(' + rightPart + ')';
            }
        }
        return leftPart + ' ' + operation + ' ' + rightPart;
    }

    @Override 
    public int hashCode() {
        return leftExpr.hashCode() + prime * (rightExpr.hashCode() + prime * getClass().hashCode());
    }
}
