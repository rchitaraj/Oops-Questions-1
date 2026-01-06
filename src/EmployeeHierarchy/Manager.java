package EmployeeHierarchy;
public class Manager extends Employee {
    private double ExtraAllowance;
    Manager(String name, int salary, double ExtraAllowance) {
        super(name, salary);
        this.ExtraAllowance = ExtraAllowance;
    }
    public void setExtraAllowance(double ExtraAllowance){
    this.ExtraAllowance=ExtraAllowance;
    }
    public double getExtraAllowance() {
        return ExtraAllowance;
    }
    public double getManagerTotalSalary(){
        return getSalary()+ (getSalary() *ExtraAllowance/100);
    }
}
