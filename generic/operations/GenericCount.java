package expression.generic.operations;

import expression.generic.GenericPrioritized;
import expression.generic.types.GenericType;

public class GenericCount<V> extends GenericUnaryOperation<V> {
    public GenericCount(GenericType<V> type, GenericPrioritized<V> expr) {
        super(type, expr);
    }

    @Override
    protected V proceed(V exprValue) {
        return type.getConst(type.count(exprValue));
    }
}
