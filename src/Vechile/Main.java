package Vechile;
// Write a base class Vehicle with method start().
// Create subclasses Car and Bike that override start().
// In main(), demonstrate method overriding using polymorphism.
public class Main {
    public static void main(String[] args) {
       //Vechile vechile=new Vechile();
        //Car car=new Car();
        Vechile v1=new Bike();
        Vechile v2=new Car();
        v1.start();
        v2.start();
    }
}
