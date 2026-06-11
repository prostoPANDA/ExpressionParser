package expression.parser;


public class MyStringSource implements MyCharSource {
    
    private final String data;
    private int pos = 0;
    private int leftBorder = 0;
    public int rightBorder = 0;

    public MyStringSource(final String data) {
        this.data = data;
    }

    @Override
    public int getLeftBorder() {
        return leftBorder;
    }

    @Override
    public int getRightBorder() {
        return rightBorder;
    }

    @Override
    public void moveBorders(int offset) {
        leftBorder -= offset;
        rightBorder -= offset;
        if (leftBorder < 0) {
            leftBorder = 0;
        }
    }

    @Override
    public void moveLeftBorder() {
        leftBorder++;
    }

    @Override
    public void moveRightBorder() {
        rightBorder++;
    }

    @Override
    public String substring() {
        return data.substring(leftBorder, rightBorder);
    }

    @Override
    public boolean hasNext() {
        return pos < data.length();
    }

    @Override
    public char next() {
        return data.charAt(pos++);
    }

    @Override
    public void movePointer(int offset) {
        pos -= offset;
    }

    public char current() {
        return data.charAt(pos);
    }

    @Override
    public IllegalArgumentException error(final String message) {
        return new IllegalArgumentException(pos + ": " + message);
    }
}
