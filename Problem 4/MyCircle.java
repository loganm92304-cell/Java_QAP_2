public class MyCircle {
    private MyPoint center;
    private double radius;

    public MyCircle(MyPoint center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public MyPoint getCenter() {
        return center;
    }

    public String toString() {
        return "Circle center " + center + " radius " + radius;
    }
}