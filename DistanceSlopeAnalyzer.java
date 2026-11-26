package distanceandslopeanalyze;

public class DistanceSlopeAnalyzer {

    public static void main(String[] args) {
       
        EngineeringPoint pointA = new EngineeringPoint(3, 4);
        EngineeringPoint pointB = new EngineeringPoint(9, 12);
        EngineeringPoint pointC = new EngineeringPoint(3, 15); 

        // First test using point a and b
        analyzePoints("Point A", pointA, "Point B", pointB);

        // Second test using point a and c
        analyzePoints("Point A", pointA, "Point C", pointC);

        // Third test after updating point c
        pointC.setX(6);
        pointC.setY(2);
        analyzePoints("Point B", pointB, "Point C (Updated)", pointC);
    }

    public static void analyzePoints(String name1, EngineeringPoint p1, String name2, EngineeringPoint p2) {
        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====");
        System.out.println(name1 + ": (" + p1.getX() + ", " + p1.getY() + ")");
        System.out.println(name2 + ": (" + p2.getX() + ", " + p2.getY() + ")");
        
        // Find distance
        double run = p2.getX() - p1.getX();
        double rise = p2.getY() - p1.getY();
        double distance = Math.sqrt((run * run) + (rise * rise));
        System.out.println("Distance: " + distance + " units");

        // Find slope and check for vertical lines
        if (run == 0) {
            System.out.println("Slope: Undefined (Vertical Line)");
        } else {
            double slope = rise / run;
            double roundedSlope = Math.round(slope * 100.0) / 100.0;
            System.out.println("Slope: " + roundedSlope);
        }
    }
}
