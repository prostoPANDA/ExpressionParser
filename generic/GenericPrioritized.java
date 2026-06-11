package expression.generic;

public interface GenericPrioritized<V> {
    V evaluate(V a, V b, V c);
}
