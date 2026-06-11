package expression;

import java.util.List;

public class Const implements Prioritized {

    private int constant;

    public Const(int constant) {
        this.constant = constant;
    }

    @Override
    public int evaluate(int x) {
        return (int) constant;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return constant;
    }

    @Override
    public int evaluate(List <Integer> order) {
        return constant;
    }

    @Override
    public boolean equals(Object another) {
        if (another == null || another.getClass() != Const.class) {
            return false;
        }
        Const other = (Const) another;
        return constant == other.constant;
    }

    @Override
    public String toString() {
        return Integer.toString(constant);
    }

    @Override
    public String toMiniString() {
        return Integer.toString(constant);
    }

    @Override
    public int hashCode() {
        return constant;
    }

    public boolean isLeaf() {
        return true;
    }

    public int getValue() {
        return constant;
    }
}
