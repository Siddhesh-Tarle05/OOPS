package OOP_Practice.Q1_Studentt;
//Concepts: Class, object, instance variables, methods.
class student {
    private String name;
    private int rollNo;
    private int marks;

    student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    student() {
      this("unnamed",0,0);
    }
    
    public int getMarks(){
        return marks;
    }

    public void setMarks(int marks){
       if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }
    public void display() {
        System.out.println("rollNo: " + this.rollNo+ "  "+ "name: " + this.name + "  "+ "marks: " + this.marks);
    }
}

class Book{
    private String title;
    private String author;
    private float price;

    Book(String title,String author,float price){
        this.title=title;
        this.author=author;
        this.price = price;
    }
    Book(){
        this("unnamed","unnamed",0);
    }
    Book(Book b){
        this(b.title,b.author,b.price);
    }

    void display(){
        System.out.println("Book name: "+ title+ "Author: "+author+"price: "+price);
    }
}
class Main {
    public static void main(String args[]) {
        // student s1 = new student("sid", 50, 70);
        // s1.display();
        Book b1 =  new Book("legends","sid",200);
        Book b2 = new Book();
        Book b3 = new Book(b1);
        b1.display();
        b2.display();
        b3.display();

    }

}