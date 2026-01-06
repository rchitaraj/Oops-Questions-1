package ShapeArea;
import java.util.Scanner;
// Create a base class Shape with a method area().
// Extend it with Circle and Rectangle classes to calculate area.
// In main(), create objects of each and display their areas.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        final double pi=3.14;
        System.out.println("Enter the radius of circle");
        double r=sc.nextInt();
        Circle c=new Circle(pi,r);
        c.area();
        System.out.println("Enter the length of rectangle");
        int l=sc.nextInt();
        System.out.println("Enter the breadth of rectangle");
        int b=sc.nextInt();
        Rectangle re=new Rectangle(l,b);
        re.area();

    }
}
