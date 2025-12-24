import java.awt.*;
import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> pointsList = new ArrayList<>();

    public void addPoint(Point point) {
        pointsList.add(point);
    }

    public double calculatePerimeter() {
        if (pointsList.size() < 3) {
            return 0;
        }
        float perimeter = 0;
        int index = pointsList.size();
        for (int i = 0; i < pointsList.size(); i++) {
            Point p1 = pointsList.get(i);
            Point p2 = pointsList.get((i + 1)%index);
            perimeter += p1.distance(p2);
        }
        return perimeter;
    }

    public double getLongest(){
        if (pointsList.size() < 2) {
            return 0;
        }
        double longest = 0;
        int  index = pointsList.size();
        for (int i = 0; i < pointsList.size(); i++) {
            Point p1 = pointsList.get(i);
            Point p2 = pointsList.get((i + 1)%index);

            double Eroxa = p1.distance(p2);
            if (Eroxa > longest) {
                longest = Eroxa;
            }
        }
        return longest;
    }

    public double calculateArea(){
        int n =  pointsList.size();

        if (n < 3) {
            return  0;
        }
        return  calculatePerimeter()/n;
    }

    public  double getAverageSide(){
        int numside =  pointsList.size();
        if (numside < 3) {
            return 0;
        }
            double totallength = calculatePerimeter();

            double average = totallength / numside;

            return average;
    }


    // container of Points (e.g. ArrayList<Point)

    // addPoint(Point) - adds to the container

    // calculatePerimeter()

    // getAverageSide()

    // getLongestSide()
}
