package expression.generic.operations;

import expression.generic.GenericPrioritized;
import expression.generic.types.GenericType;

public class GenericAdd<V> extends GenericBinaryOperation<V> {
    public GenericAdd(GenericType<V> type, GenericPrioritized<V> leftExpr, GenericPrioritized<V> rightExpr) {
        super(type, leftExpr, rightExpr);
    }

    @Override
    protected V proceed(V leftExprValue, V rightExprValue) {
        return type.add(leftExprValue, rightExprValue);
    }
}
