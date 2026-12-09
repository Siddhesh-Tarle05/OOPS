package OOP_Practice.Q2_Book;
//Concepts: Constructor types, default constructor, copy constructor, this.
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
        Book b1 =  new Book("legends","sid",200);
        Book b2 = new Book();
        Book b3 = new Book(b1);
        b1.display();
        b2.display();
        b3.display();
    }

}