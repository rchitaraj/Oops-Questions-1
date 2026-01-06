package ShapeArea;
public class Circle extends Shape{
    double r;
    double pi;
    Circle(double r,double pi){
        this.r=r;
        this.pi=pi;
    }
    void area() {
        System.out.println("area of circle is "+ (pi*r*r));
    }
}
