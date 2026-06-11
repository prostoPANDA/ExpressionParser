package expression.generic.types;

public interface GenericType<V> {
    V add(V a, V b);
    V subtract(V a, V b);
    V multiply(V a, V b);
    V divide(V a, V b);
    V deny(V a);
    V min(V a, V b);
    V max(V a, V b);
    int count(V a);
    V getConst(Integer value);
}
