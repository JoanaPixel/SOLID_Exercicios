import javax.swing.*;

final class Size {
    private final int widht;
    private final int height;

    public Size(int widht, int height) {
        if (widht <= 0 || height <=0) {
            throw new IllegalArgumentException("Dimensões devem ser positivas!");
        }

        this.widht = widht;
        this.height = height;
    }

    public int getWidht() {
        return widht;
    }

    public int getHeight() {
        return height;
    }

    public int area() {
        return widht * height;
    }

    @Override
    public String toString() {
        return String.format("Size(%d x %d)", widht, height);
    }
}