abstract class Shape {
    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    public boolean isSquare() {
        return width == height;
    }
}

class Triangle extends Shape {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double calculateArea() {
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    public boolean isRightAngled() {
        double a = sideA * sideA;
        double b = sideB * sideB;
        double c = sideC * sideC;
        return Math.abs(a + b - c) < 0.0001 || Math.abs(a + c - b) < 0.0001 || Math.abs(b + c - a) < 0.0001;
    }
}

public class Task03 {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(3, 5);
        System.out.println("Rectangle Area: " + rect.calculateArea());
        System.out.println(rect.isSquare() ? "This Rectangle is a Square." : "This Rectangle is not a Square.");
        System.out.println();
        Triangle tri = new Triangle(13, 7, Math.sqrt(218));
        System.out.println("Triangle Area: " + tri.calculateArea());
        System.out.println(tri.isRightAngled() ? "This Triangle is a right-angled Triangle." : "This Triangle is not a right-angled Triangle.");
    }
}
