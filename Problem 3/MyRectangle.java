public class MyRectangle {
    private MyPoint topLeft;
    private MyPoint bottomRight;

    public MyRectangle(MyPoint topLeft, MyPoint bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

    public double getWidth() {
        return Math.abs(bottomRight.getX() - topLeft.getX());
    }

    public double getHeight() {
        return Math.abs(topLeft.getY() - bottomRight.getY());
    }

    public double getArea() {
        return getWidth() * getHeight();
    }

    public MyPoint getCenter() {
        int centerX = (topLeft.getX() + bottomRight.getX()) / 2;
        int centerY = (topLeft.getY() + bottomRight.getY()) / 2;
        return new MyPoint(centerX, centerY);
    }

    public String toString() {
        return "Rectangle TL" + topLeft + " BR" + bottomRight;
    }
}