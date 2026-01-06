package MultilevelInheritance;
public class Main {
    public static void main(String[] args) {
        Animal animal=new Animal();
        animal.eat();
        System.out.println("==================");
        Mammal mammal=new Mammal();
        mammal.eat();
        mammal.walk();
        System.out.println("==================");
        Dog dog=new Dog();
        dog.eat();
        dog.walk();
        dog.bark();
    }
}
