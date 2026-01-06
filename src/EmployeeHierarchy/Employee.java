package EmployeeHierarchy;
class Employee {
    String name;
    private int salary;
    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
    public void setSalary(int salary){
        this.salary=salary;
    }
    public int getSalary(){
        return salary;
    }
}
