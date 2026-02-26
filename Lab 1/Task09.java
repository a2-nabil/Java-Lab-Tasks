class Product {
    String name;
    double price;
    String category;
    
    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
    
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);
        System.out.println();
    }
}

public class Task09 {
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 999.99, "Electronics");
        Product p2 = new Product("Headphones", 149.99, "Electronics");
        Product p3 = new Product("Shoes", 89.99, "Sports");
        
        System.out.println("Product 1:");
        p1.display();
        
        System.out.println("Product 2:");
        p2.display();
        
        System.out.println("Product 3:");
        p3.display();
    }
}
