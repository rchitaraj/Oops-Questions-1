package HierarchicalInheritance;

public class Student extends Person {
    private int studentid;
    public Student(int studentid,String name,int age) {
        super(name,age);
        this.studentid=studentid;
    }
    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }
    public int getStudentid(){
        return studentid;
    }
}
