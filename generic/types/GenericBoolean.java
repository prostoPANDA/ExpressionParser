package expression.generic.types;

import expression.exceptions.DBZException;

public class GenericBoolean implements GenericType<Boolean> {
    @Override
    public Boolean add(Boolean a, Boolean b) {
        return a || b;
    }

    @Override
    public Boolean subtract(Boolean a, Boolean b) {
        return a ^ b;
    }

    @Override
    public Boolean multiply(Boolean a, Boolean b) {
        return a && b;
    }

    @Override
    public Boolean divide(Boolean a, Boolean b) {
        if (!b) {
            throw new DBZException("Division by zero");
        }
        return a;
    }

    @Override
    public Boolean deny(Boolean a) {
        return a;
    }

    @Override
    public Boolean min(Boolean a, Boolean b) {
        return a && b;
    }

    @Override
    public Boolean max(Boolean a, Boolean b) {
        return a || b;
    }

    @Override
    public int count(Boolean a) {
        if (a) {
            return 1;
        }
        return 0;
    }

    @Override
    public Boolean getConst(Integer value) {
        return value != 0;
    }
}
