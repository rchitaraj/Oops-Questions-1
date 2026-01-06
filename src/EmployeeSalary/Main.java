package EmployeeSalary;
//private variables: id, name, salary
//  a method applyBonus(double percentage) that increases salary.
//Demonstrate encapsulation by accessing salary only through setter/getter methods.
public class Main {
    public static void main(String[] args) {
        Employee obj1=new Employee(2343,"Akhilesh",20000);
        obj1.applyBonus(10);
        obj1.displayEmployeeSalary();
        obj1.getSalary();
    }
}
