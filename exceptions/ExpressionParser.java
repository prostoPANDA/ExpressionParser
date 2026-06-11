package expression.exceptions;

import expression.*;
import expression.parser.MyBaseParser;
import expression.parser.MyCharSource;
import expression.parser.MyStringSource;

import java.util.*;


public final class ExpressionParser implements TripleParser, ListParser {

    @Override
    public TripleExpression parse(String expression) {
        return parse(expression, List.of("x", "y", "z"));
    }

    @Override
    public SimpleExpression parse(String expression, List<String> variables) {
        return new TripleListExpressionParser(new MyStringSource(expression), variables).parse();
    }

    private static class TripleListExpressionParser extends MyBaseParser {
        private final List<String> variables;
        private final Map<Character, Character> brackets = Map.of('(', ')', '[', ']', '{', '}');
        private final Set<Character> specialSymbols = Set.of('+', '-', '*', '/', '(', ')', '[', ']', '{', '}');

        public TripleListExpressionParser(final MyCharSource source, List<String> variables) {
            super(source);
            this.variables = List.copyOf(variables);
        }

        public SimpleExpression parse() {
            if (eof()) {
                throw error("Expression is considered to be empty");
            }
            final SimpleExpression result = parseExpression();
            if (eof()) {
                return result;
            }
            throw error("End of Expression expected, got " + "'" + take() + "': " + getNeighbourhood());
        }

        private Prioritized parseExpression() {
            return parseMinMax();
        }

        private Prioritized parseMinMax() {
            Prioritized result = parseAddSub();
            while (true) {
                skipSpace();
                if (take("min")) {
                    if (!specialSymbols.contains(current()) && !skipSpace()) {
                        throw error("Couldn't parse Min: " + getNeighbourhood());
                    }
                    result = new Min(result, parseAddSub());
                } else if (take("max")) {
                    if (!specialSymbols.contains(current()) && !skipSpace()) {
                        throw error("Couldn't parse Max: " + getNeighbourhood());
                    }
                    result = new Max(result, parseAddSub());
                } else {
                    return result;
                }
            }
        }

        private Prioritized parseAddSub() {
            Prioritized result = parseMulDiv();
            while (true) {
                skipSpace();
                if (take('+')) {
                    result = new CheckedAdd(result, parseMulDiv());
                } else if (take('-')) {
                    result = new CheckedSubtract(result, parseMulDiv());
                } else {
                    return result;
                }
            }
        }

        private Prioritized parseMulDiv() {
            Prioritized result = parseFactor();
            while (true) {
                skipSpace();
                if (take('*')) {
                    result = new CheckedMultiply(result, parseFactor());
                } else if (take('/')) {
                    result = new CheckedDivide(result, parseFactor());
                } else {
                    return result;
                }
            }
        }

        private Prioritized parseFactor() {
            skipSpace();
            if (take('-')) {
                if (between('0', '9')) {
                    return new Const(parseNumber(true));
                }
                skipSpace();
                return new CheckedNegate(parseFactor());
            } else if (test('(') || test('[') || test('{')) {
                char close = brackets.get(take());
                Prioritized result = parseExpression();
                skipSpace();
                expect(close);
                return result;
            } else if (between('0', '9')) {
                return new Const(parseNumber(false));
            } else {
                StringBuilder sequenceOfSymbols = new StringBuilder();
                while (!eof() && !isSpace(current()) && !specialSymbols.contains(current())) {
                    sequenceOfSymbols.append(take());
                }
                String potentialName = sequenceOfSymbols.toString();
                for (int i = 0; i < variables.size(); i++) {
                    if (potentialName.equals(variables.get(i))) {
                        return new Variable(potentialName, i);
                    }
                }
                throw error("Unexpected sequence of symbols: " + getNeighbourhood());
            }
        }

        
        private int parseNumber(boolean sign) {
            StringBuilder number = new StringBuilder();
            if (sign) {
                number.append('-');
            }
            takeDigits(number);
            try {
                return Integer.parseInt(number.toString());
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
