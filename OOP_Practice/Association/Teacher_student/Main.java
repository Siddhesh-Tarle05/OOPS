package OOP_Practice.Association.Teacher_student;
//One-to-Many Association

import java.util.ArrayList;

class Teacher{
    private int teacherId;
    private String name;
    private ArrayList<Student>students= new ArrayList<>();
    Teacher(int teacherId,String name,Student s){
        this.teacherId=teacherId;
        this.name=name;
        students.add(s);
    }
    public void addStudent(Student s){
        students.add(s);
    }
    public void removeStudent(int rollNo){
        for(int i=0;i<students.size();i++){
            if(students.get(i).getRoll()==rollNo){
                students.remove(i);
            }
        }
    }
    public void displayStudents(){
        for(int i=0;i<students.size();i++){
            Student s = students.get(i);
            System.out.println("RollNo: "+s.getRoll()+" marks: "+s.getMarks()+" name: "+s.getName());
        }
    }
    public void displayNumberOfStudents(){
          System.out.println(students.size());
    }
}
class Student{
    private int rollNo;
    private int marks;
    private String name;
    Student(int rollNo,int marks,String name){
        this.rollNo=rollNo;
        this.marks=marks;
        this.name=name;
    }
    public int getRoll(){
        return rollNo;
    }
    public int getMarks(){
        return marks;
    }
    public String getName(){
        return name;
    }
}
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(1, 10, "Sid");
        Student s2 = new Student(2, 20, "Siddhu");
        Student s3 = new Student(3, 30, "Siddhesh");
        Teacher t1 = new Teacher(1, "sid", s1);
        t1.addStudent(s2);
        t1.addStudent(s3);
        t1.displayStudents();
        t1.displayNumberOfStudents();
    }
}
