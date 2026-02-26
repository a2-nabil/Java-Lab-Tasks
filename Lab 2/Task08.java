class Shape {
    public void displayType() {
        System.out.println("Type of shape: " + getShapeName());
    }

    protected String getShapeName() {
        return "Shape";
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    protected String getShapeName() {
        return "Circle";
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    protected String getShapeName() {
        return "Rectangle";
    }
}

public class Task08 {
    public static void main(String[] args) {
        Circle nxtCircle = new Circle(5.0);
        Rectangle nxtRectangle = new Rectangle(4.0, 6.0);
        nxtCircle.displayType();
        nxtRectangle.displayType();
    }
}
