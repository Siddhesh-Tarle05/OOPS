package OOP_Practice.Dependency.Student_Result_System;
class Student{
    private String name;
    private int roll_no;
    private int sub1;
    private int sub2;
    private int sub3;
    Student(String name,int roll_no,int sub1,int sub2,int sub3){
        this.name = name;
        this.roll_no=roll_no;
        this.sub1=sub1;
        this.sub2=sub2;
        this.sub3=sub3;
    }
    public int getMarks1(){
        return sub1;
    }
    public int getMarks2(){
        return sub2;
    }
    public int getMarks3(){
        return sub3;
    }
    public String getName(){
        return name;
    }
    public int getRoll(){
        return roll_no;
    }
}
class ResultCalculator{
    public double getTotalMarks(Student s){
        double totalMarks=s.getMarks1()+s.getMarks2()+s.getMarks3();
        return totalMarks;
    }
    public double getPercentage(double totalMarks){
        return (totalMarks/300)*100;
    } 
}
class ResultPrinter{
    public static void PrintResult(Student s){
        ResultCalculator r = new ResultCalculator();
        String name = s.getName();
        int roll_no=s.getRoll();
        double totalMarks=r.getTotalMarks(s);
        double percentage = r.getPercentage(totalMarks);
        System.out.println("Student: "+name);
        System.out.println("Roll No: "+roll_no);
        System.out.println("Total Marks: "+totalMarks);
        System.out.println("Percentage: "+percentage);
    }
}
public class Main {
    public static void main(String[] args) {
        Student s = new Student("Sid", 10, 90, 70, 40);
        ResultPrinter.PrintResult(s);
    }
}
