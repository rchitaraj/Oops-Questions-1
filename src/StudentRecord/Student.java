package StudentRecord;
public class Student {
    private int rollNo;
    private String name;
    private int marks;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setMarks(int marks){
        this.marks=marks;
    }
    public int getRollNo(){
        return rollNo;
    }
    public String getName(){
        return name;
    }
    public int getMarks(){
        return marks;
    }
    public void displayStudentRecord(){
        System.out.println("The roll no student is "+rollNo);
        System.out.println("The name of student is "+ name);
        System.out.println("The marks of student is "+ marks);
    }
}

