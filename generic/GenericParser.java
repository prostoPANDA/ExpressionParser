package expression.generic;


import java.util.Set;
import expression.parser.*;
import expression.generic.operations.*;
import expression.generic.types.GenericType;

public class GenericParser<V> {

    public GenericPrioritized<V> parse(String expression, GenericType<V> type) {
        return new ExpressionParser<V>(new MyStringSource(expression), type).parse();
    }

    private static class ExpressionParser<V> extends MyBaseParser {
        private final GenericType<V> type;
        private final Set<Character> specialSymbols = Set.of('+', '-', '*', '/', '(', ')');

        public ExpressionParser(final MyCharSource source, GenericType<V> type) {
            super(source);
            this.type = type;
        }

        public GenericPrioritized<V> parse() {
            if (eof()) {
                throw error("Expression is considered to be empty");
            }
            final GenericPrioritized<V> result = parseExpression();
            if (eof()) {
                return result;
            }
            throw error("End of Expression expected, got " + "'" + take() + "': " + getNeighbourhood());
        }

        private GenericPrioritized<V> parseExpression() {
            return parseMinMax();
        }

        private GenericPrioritized<V> parseMinMax() {
            GenericPrioritized<V> result = parseAddSub();
            
            while (true) {
                skipSpace();
                if (take("min")) {
                    if (!specialSymbols.contains(current()) && !skipSpace()) {
                        throw error("Couldn't parse Min: " + getNeighbourhood());
                    }
                    result = new GenericMin<V>(type, result, parseAddSub());
                } else if (take("max")) {
                    if (!specialSymbols.contains(current()) && !skipSpace()) {
                        throw error("Couldn't parse Max: " + getNeighbourhood());
                    }
                    result = new GenericMax<V>(type, result, parseAddSub());
                } else {
                    return result;
                }
            }
        }

        private GenericPrioritized<V> parseAddSub() {
            GenericPrioritized<V> result = parseMulDiv();
            while (true) {
                skipSpace();
                if (take('+')) {
                    result = new GenericAdd<V>(type, result, parseMulDiv());
                } else if (take('-')) {
                    result = new GenericSubtract<V>(type, result, parseMulDiv());
                } else {
                    return result;
                }
            }
        }

        private GenericPrioritized<V> parseMulDiv() {
            GenericPrioritized<V> result = parseFactor();
            while (true) {
                skipSpace();
                if (take('*')) {
                    result = new GenericMultiply<V>(type, result, parseFactor());
                } else if (take('/')) {
                    result = new GenericDivide<V>(type, result, parseFactor());
                } else {
                    return result;
                }
            }
        }

        private GenericPrioritized<V> parseFactor() {
            skipSpace();
            if (take("count")) {
                return new GenericCount<V>(type, parseFactor());
            } else if (take('-')) {
                if (between('0', '9')) {
                    return new GenericConst<V>(parseNumber(true));
                }
                skipSpace();
                return new GenericDeny<V>(type, parseFactor());
            } else if (take('(')) {
                GenericPrioritized<V> result = parseExpression();
                skipSpace();
                expect(')');
                return result;
            } else if (between('0', '9')) {
                return new GenericConst<V>(parseNumber(false));
            } else {
                if (test('x') || test('y') || test('z')) {
                    return new GenericVariable<V>(take());
                }
                throw error("Unexpected sequence of symbols: " + getNeighbourhood());
            }
        }

        
        private V parseNumber(boolean sign) {
            StringBuilder number = new StringBuilder();
            if (sign) {
                number.append('-');
            }
            takeDigits(number);
            try {
                return type.getConst(Integer.parseInt(number.toString()));
            } catch (NumberFormatException exception) {
                throw error("Couldn't parse such a number: " + number.toString());
            }
        }

        private void takeDigits(final StringBuilder sb) {
            while (between('0', '9')) {
                sb.append(take());
            }
        }

        private boolean skipSpace() {
            boolean flag = false;
            while (isSpace(current()) && !eof()) {
                take();
                flag = true;
            }
            return flag;
        }

        private boolean isSpace(char ch) {
            return Character.isWhitespace(ch);
        }
    }
}
