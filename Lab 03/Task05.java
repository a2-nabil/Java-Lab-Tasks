class Device {
    protected String brand;
    protected int totalUnit;

    public Device(String brand, int totalUnit) {
        this.brand = brand;
        this.totalUnit = totalUnit;
    }

    public int sumOfDigits(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}

class Phone extends Device {
    private String operatingSystem;

    public Phone(String brand, int totalUnit, String operatingSystem) {
        super(brand, totalUnit);
        this.operatingSystem = operatingSystem;
    }

    public void displayInfo() {
        System.out.println("Phone Information:");
        System.out.println("Brand: " + brand);
        System.out.println("Total Unit: " + totalUnit);
        System.out.println("Operating System: " + operatingSystem);
        System.out.println("The sum of " + totalUnit + " is " + sumOfDigits(totalUnit) + ".");
    }
}

class Laptop extends Device {
    private double screenSize;

    public Laptop(String brand, int totalUnit, double screenSize) {
        super(brand, totalUnit);
        this.screenSize = screenSize;
    }

    public void displayInfo() {
        System.out.println("Laptop Information:");
        System.out.println("Brand: " + brand);
        System.out.println("Total Unit: " + totalUnit);
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("The sum of " + totalUnit + " is " + sumOfDigits(totalUnit) + ".");
    }
}

public class Task05 {
    public static void main(String[] args) {
        Phone phone = new Phone("Apple", 150, "iOS");
        phone.displayInfo();
        System.out.println();
        Laptop laptop = new Laptop("Dell", 125, 15.6);
        laptop.displayInfo();
    }
}
