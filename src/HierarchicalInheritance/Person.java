package HierarchicalInheritance;
public class Person {
    String name;
    int age;
    public Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    void showDetails(){
        System.out.println(name+" is eating ");
        System.out.println("This is her/his "+age);
    }
}
