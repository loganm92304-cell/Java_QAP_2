import java.util.ArrayList;

public class CampusMap {
    private ArrayList<MyRectangle> buildings = new ArrayList<>();
    private ArrayList<MyLine> walkways = new ArrayList<>();
    private ArrayList<MyCircle> fountains = new ArrayList<>();

    public void addBuilding(MyRectangle building) {
        buildings.add(building);
    }

    public void addWalkway(MyRectangle from, MyRectangle to) {
        if (!buildings.contains(from) || !buildings.contains(to)) {
            System.out.println("Error: One or both buildings not found.");
            return;
        }

        MyLine walkway = new MyLine(from.getCenter(), to.getCenter());
        walkways.add(walkway);
    }

    public void addFountain(MyCircle fountain) {
        fountains.add(fountain);
    }

    public double calculateTotalWalkwayLength() {
        double total = 0;
        for (MyLine line : walkways) {
            total += line.getLength();
        }
        return total;
    }

    public double calculateTotalFountainArea() {
        double total = 0;
        for (MyCircle circle : fountains) {
            total += circle.getArea();
        }
        return total;
    }

    public boolean isWalkwayFromTo(MyRectangle from, MyRectangle to) {
        MyPoint c1 = from.getCenter();
        MyPoint c2 = to.getCenter();

        for (MyLine line : walkways) {
            if ((line.getBegin().distance(c1) == 0 &&
                 line.getEnd().distance(c2) == 0) ||
                (line.getBegin().distance(c2) == 0 &&
                 line.getEnd().distance(c1) == 0)) {
                return true;
            }
        }
        return false;
    }
}