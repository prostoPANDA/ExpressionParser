package expression.generic.operations;

import expression.generic.GenericPrioritized;
import expression.generic.types.GenericType;

public class GenericSubtract<V> extends GenericBinaryOperation<V> {
    public GenericSubtract(GenericType<V> type, GenericPrioritized<V> leftExpr, GenericPrioritized<V> rightExpr) {
        super(type, leftExpr, rightExpr);
    }

    @Override
    protected V proceed(V leftExprValue, V rightExprValue) {
        return type.subtract(leftExprValue, rightExprValue);
    }
}
