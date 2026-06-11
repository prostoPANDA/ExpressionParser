package expression.generic.operations;

import expression.generic.GenericPrioritized;

public class GenericConst<V> implements GenericPrioritized<V> {
    
    private V constant;

    public GenericConst(V constant) {
        this.constant = constant;
    }

    @Override
    public V evaluate(V x, V y, V z) {
        return constant;
    }
}
