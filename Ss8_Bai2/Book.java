package Ss8_Bai2;

public class Book {
    String title;
    String author;
    double price;

    //contructor tham so trung ten thuoc tinh
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    // phuowng thuc bo tro de in thong tin
    public void displayInfo () {
        System.out.println("Titile" + this.title);
        System.out.println("Author" + this.author);
        System.out.println("Price" + this.price + " USD");
    }

}
