package expression.generic.operations;

import expression.generic.GenericPrioritized;

public class GenericVariable<V> implements GenericPrioritized<V> {
    
    private String variable;

    public GenericVariable(String variable) {
        this.variable = variable;
    }

    public GenericVariable(char variable) {
        this(Character.toString(variable));
    }

    @Override
    public V evaluate(V x, V y, V z) {
        return switch (variable) {
            case "x" -> x;
            case "y" -> y;
            case "z" -> z;
            default -> throw new IllegalArgumentException("Wrong variable name: " + variable);
        };
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof GenericVariable<?>) {
            GenericVariable<?> another = (GenericVariable<?>) other;
            return variable.equals(another.variable);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return variable.hashCode();
    }

    public boolean isLeaf() {
        return true;
    }
}
