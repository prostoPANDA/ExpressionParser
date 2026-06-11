package expression.generic.operations;

import expression.generic.GenericPrioritized;
import expression.generic.types.GenericType;
public abstract class GenericUnaryOperation<V> implements GenericPrioritized<V> {
    
    protected final GenericType<V> type;
    protected final GenericPrioritized<V> expr;

    public GenericUnaryOperation(GenericType<V> type, GenericPrioritized<V> expr) {
        this.type = type;
        this.expr = expr;
    }

    protected abstract V proceed(V exprValue);

    @Override
    public V evaluate(V x, V y, V z){
        return proceed(expr.evaluate(x, y, z));
    }

    public boolean isLeaf() {
        return true;
    }
}
