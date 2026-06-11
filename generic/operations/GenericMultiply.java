package expression.generic.operations;

import expression.generic.types.GenericType;
import expression.generic.GenericPrioritized;

public class GenericMultiply<V> extends GenericBinaryOperation<V> {
    public GenericMultiply(GenericType<V> type, GenericPrioritized<V> leftExpr, GenericPrioritized<V> rightExpr) {
        super(type, leftExpr, rightExpr);
    }

    @Override
    protected V proceed(V leftExprValue, V rightExprValue) {
        return type.multiply(leftExprValue, rightExprValue);
    }
}
