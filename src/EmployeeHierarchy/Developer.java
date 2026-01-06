package EmployeeHierarchy;
public class Developer extends Employee {
    private int OvertimePay;
    final int OTPayment=250;
    Developer(String name, int salary, int OvertimePay) {
        super(name, salary);
        this.OvertimePay = OvertimePay;
    }
    public void setOvertimePay(int OvertimePay) {
        this.OvertimePay=OvertimePay;
    }
    public int getOvertimePay(){
        return OvertimePay;
    }
    public int getDeveloperTotalSalary(){
        return (getSalary()+OvertimePay*OTPayment);
    }
}


