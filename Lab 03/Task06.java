import java.util.LinkedHashSet;
import java.util.Set;

class Beverage {
    protected String name;
    protected double price;

    public Beverage(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public Set<Character> findDuplicateChars(String str) {
        Set<Character> duplicates = new LinkedHashSet<>();
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isLetter(c)) {
                for (int j = i + 1; j < str.length(); j++) {
                    if (str.charAt(j) == c) {
                        duplicates.add(c);
                        break;
                    }
                }
            }
        }
        return duplicates;
    }
}

class Coffee extends Beverage {
    private String caffeineLevel;

    public Coffee(String name, double price, String caffeineLevel) {
        super(name, price);
        this.caffeineLevel = caffeineLevel;
    }

    public void displayInfo() {
        System.out.println("Coffee Information:");
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Caffeine Level: " + caffeineLevel);
        Set<Character> dups = findDuplicateChars(name);
        System.out.println("Duplicate Character: " + dups);
    }
}

class Soda extends Beverage {
    private String diet;

    public Soda(String name, double price, String diet) {
        super(name, price);
        this.diet = diet;
    }

    public void displayInfo() {
        System.out.println("Soda Information:");
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
        System.out.println("Diet: " + diet);
        Set<Character> dups = findDuplicateChars(name);
        System.out.println("Duplicate Character: " + dups);
    }
}

public class Task06 {
    public static void main(String[] args) {
        Coffee coffee = new Coffee("Espresso", 3.5, "80 mg");
        coffee.displayInfo();
        System.out.println();
        Soda soda = new Soda("Coca-Cola", 1.99, "No");
        soda.displayInfo();
    }
}
