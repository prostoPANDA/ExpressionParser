package expression;

public interface TreeNode extends Prioritized {
    int priority();
    boolean isOppositeClass();
    boolean isReverseOperation();
    boolean rightBrackets();
}
