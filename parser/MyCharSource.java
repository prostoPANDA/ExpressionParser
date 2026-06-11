package expression.parser;

public interface MyCharSource {
    boolean hasNext();
    char next();
    char current();
    void movePointer(int offset);
    IllegalArgumentException error(String message);
    int getLeftBorder();
    int getRightBorder();
    void moveLeftBorder();
    void moveRightBorder();
    void moveBorders(int offset);
    String substring();
}
