package expression.generic.operations;

import expression.generic.GenericPrioritized;
import expression.generic.types.GenericType;

public abstract class GenericBinaryOperation<V> implements GenericPrioritized<V> {
        
    protected final GenericType<V> type;
    protected final GenericPrioritized<V> leftExpr;
    protected final GenericPrioritized<V> rightExpr;

    public GenericBinaryOperation(GenericType<V> type, GenericPrioritized<V> leftExpr, GenericPrioritized<V> rightExpr) {
        this.type = type;
        this.leftExpr = leftExpr;
        this.rightExpr = rightExpr;
    }

    abstract protected V proceed(V leftExprValue, V rightExprValue);

    @Override
    public V evaluate(V x, V y, V z){
        return proceed(leftExpr.evaluate(x, y, z), rightExpr.evaluate(x, y, z));
    }
}
