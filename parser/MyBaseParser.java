package expression.parser;

public class MyBaseParser {

    private static final int bufferSize = 20;
    private static final char END = 0;
    private final MyCharSource source;
    private char ch = 0xffff;

    protected MyBaseParser(final MyCharSource source) {
        this.source = source;
        take();
    }

    protected char current() {
        return ch;
    }

    protected char take() {
        final char result = ch;
        ch = source.hasNext() ? source.next() : END;
        if (ch != END) {
            source.moveRightBorder();
            if (bufferSize < source.getRightBorder() - source.getLeftBorder()) {
                source.moveLeftBorder();
            }
        }
        return result;
    }

    protected boolean test(final char expected) {
        return ch == expected;
    }

    protected String getNeighbourhood() {
        for (int i = 0; i < bufferSize; i++) {
            if (eof()) {
                break;
            }
            take();
        }
        return source.substring();
    }

    protected boolean test(final String expected) {
        char res = ch;
        for (int i = 0; i < expected.length(); i++) {
            if (eof() || !test(expected.charAt(i))) {
                ch = res;
                source.moveBorders(i);
                source.movePointer(i);
                return false;
            }
            take();
        }
        ch = res;
        source.moveBorders(expected.length());
        source.movePointer(expected.length());
        return true;
    }

    protected boolean take(final char expected) {
        if (test(expected)) {
            take();
            return true;
        }
        return false;
    }

    protected boolean take(final String expected) {
        char res = ch;
        for (int i = 0; i < expected.length(); i++) {
            if (eof() || !test(expected.charAt(i))) {
                ch = res;
                source.moveBorders(i);
                source.movePointer(i);
                return false;
            }
            take();
        }
        return true;
    }

    protected void expect(final char expected) {
        if (!take(expected)) {
            throw error("Expected '" + expected + "', found '" + ch + "': " + getNeighbourhood());
        }
    }

    protected void expect(final String value) {
        for (final char c : value.toCharArray()) {
            expect(c);
        }
    }

    protected boolean eof() {
        return take(END);
    }

    protected IllegalArgumentException error(final String message) {
        return source.error(message);
    }

    protected boolean between(final char from, final char to) {
        return from <= ch && ch <= to;
    }
}
