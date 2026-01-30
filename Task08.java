class Book {
    String title;
    int year;
    String author;
    
    Book(String title, int year, String author) {
        this.title = title;
        this.year = year;
        this.author = author;
    }
    
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
        System.out.println("Author: " + author);
        System.out.println();
    }
}

public class Task08 {
    public static void main(String[] args) {
        Book b1 = new Book("The Great Gatsby", 1925, "F. Scott Fitzgerald");
        Book b2 = new Book("1984", 1949, "George Orwell");
        Book b3 = new Book("Harry Potter", 1997, "J.K. Rowling");
        
        System.out.println("Book 1:");
        b1.display();
        
        System.out.println("Book 2:");
        b2.display();
        
        System.out.println("Book 3:");
        b3.display();
    }
}
