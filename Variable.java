package expression;

import java.util.List;

public class Variable implements Prioritized {

    private String variable;
    private int number;

    public Variable(String variable) {
        this.variable = variable;
    }

    public Variable(int number) {
        this.number = number;
    }

    public Variable(String variable, int number) {
        this.variable = variable;
        this.number = number;
    }

    public Variable(char variable) {
        this(Character.toString(variable));
    }

    @Override
    public int evaluate(int x) {
        return x;
    }

    @Override
    public int evaluate(List <Integer> order) {
        return order.get(number);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        if (variable.equals("x")) {
            return x;
        } else if (variable.equals("y")) {
            return y;
        } else {
            return z;
        }
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || other.getClass() != Variable.class) {
            return false;
        }
        Variable opother = (Variable) other;
        return variable.equals(opother.variable);
    }

    @Override
    public String toString() {
        return variable;
    }

    @Override
    public String toMiniString() {
        return variable;
    }

    @Override
    public int hashCode() {
        return variable.hashCode();
    }

    public boolean isLeaf() {
        return true;
    }
}
