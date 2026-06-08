public class TestMyRectangle {
    public static void main(String[] args) {
        MyRectangle rect = new MyRectangle(
                new MyPoint(0, 10),
                new MyPoint(10, 0)
        );

        System.out.println(rect);
        System.out.println("Area: " + rect.getArea());
        System.out.println("Center: " + rect.getCenter());
    }
}