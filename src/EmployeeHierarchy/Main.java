package EmployeeHierarchy;
//Write a base class Employee with variables name and salary. Create subclasses:
//Manager → has extra allowance
//Developer → has overtime pay
//In main(), calculate total salary for both.
public class Main {
    public static void main(String[] args) {
        Manager man = new Manager("Arushi",50000,15);
        Developer dev=new Developer("Archita",40000,10);
        System.out.println(man.name+" the total salary is "+man.getManagerTotalSalary());
        System.out.println(dev.name+" the total salary is "+dev.getDeveloperTotalSalary());
    }
}
