class Vehicle {
    protected String makeBy;
    protected int makingYear;

    public Vehicle(String makeBy, int makingYear) {
        this.makeBy = makeBy;
        this.makingYear = makingYear;
    }

    public void displayInfo() {
        System.out.println("Make: " + makeBy);
        System.out.println("Year: " + makingYear);
    }

    public boolean isYearPalindrome() {
        String yearStr = String.valueOf(makingYear);
        int left = 0;
        int right = yearStr.length() - 1;
        while (left < right) {
            if (yearStr.charAt(left) != yearStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String makeBy, int makingYear, int numberOfDoors) {
        super(makeBy, makingYear);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void displayInfo() {
        System.out.println("Car Information:");
        super.displayInfo();
        System.out.println("Number of doors: " + numberOfDoors);
        if (isYearPalindrome()) {
            System.out.println("This Car manufacturing year is a palindrome.");
        } else {
            System.out.println("The Car manufacturing year is not a palindrome.");
        }
    }
}

class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String makeBy, int makingYear, boolean hasSidecar) {
        super(makeBy, makingYear);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void displayInfo() {
        System.out.println("Motorcycle Information:");
        super.displayInfo();
        System.out.println("Has sidecar: " + hasSidecar);
        if (isYearPalindrome()) {
            System.out.println("This Motorcycle manufacturing year is a palindrome.");
        } else {
            System.out.println("The Motorcycle manufacturing year is not a palindrome.");
        }
    }
}

public class Task01 {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2002, 4);
        car.displayInfo();
        System.out.println();
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2003, true);
        motorcycle.displayInfo();
    }
}