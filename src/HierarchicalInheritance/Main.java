package HierarchicalInheritance;
public class Main {
    public static void main(String[] args) {
        Person p=new Person("Archita",23);
        p.showDetails();
        Teacher t=new Teacher(60000,"Akhilesh",53);
        System.out.println(t.name+" is teacher of age "+t.age+" and his salary is "+ t.getSalary());
        Student s=new Student(234,"Aditya",25);
        System.out.println(s.name+" is student of age "+s.age+ " and his is is "+s.getStudentid());
    }
}
