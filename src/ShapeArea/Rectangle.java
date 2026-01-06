package ShapeArea;

public class Rectangle extends Shape {
    int l;
    int b;
    Rectangle(int l,int b){
        this.l=l;
        this.b=b;
    }
    void area(){
        System.out.println("area of rectangle is "+(l*b));
    }
}
