package EmployeeSalary;
public class Employee {
    private int id;
    private String name;
    private int salary;
    Employee(int id,String name,int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getSalary() {
        return salary;
    }
    public void applyBonus(int percentage){
        salary =salary+(salary*percentage/100);
        System.out.println("The increased salary is "+ salary);
    }
    public void displayEmployeeSalary(){
        System.out.println("The original salary of employee is "+salary);
    }
}
