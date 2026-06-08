public class TestCampusMap {
    public static void main(String[] args) {

        CampusMap campus = new CampusMap();

        MyRectangle science = new MyRectangle(new MyPoint(100, 400), new MyPoint(300, 200));
        MyRectangle library = new MyRectangle(new MyPoint(500, 600), new MyPoint(700, 400));

        campus.addBuilding(science);
        campus.addBuilding(library);

        campus.addWalkway(science, library);

        MyCircle fountain = new MyCircle(new MyPoint(400, 300), 50);
        campus.addFountain(fountain);

        System.out.println("Total Walkway Length: " + campus.calculateTotalWalkwayLength());
        System.out.println("Total Fountain Area: " + campus.calculateTotalFountainArea());
        System.out.println("Walkway exists? " + campus.isWalkwayFromTo(science, library));
    }
}