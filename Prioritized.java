package expression;

import expression.exceptions.SimpleExpression;

public interface Prioritized extends Expression, SimpleExpression {
    boolean isLeaf();
}
