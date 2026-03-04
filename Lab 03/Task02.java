class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void makeSound() {
    }

    public long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}

class Dog extends Animal {
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("The dog barks.");
    }

    public void displayInfo() {
        System.out.println("Dog Name: " + name);
        System.out.println("Age: " + age);
        makeSound();
        System.out.println("The factorial of " + age + " is " + factorial(age));
    }
}

class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("The cat meows.");
    }

    public void displayInfo() {
        System.out.println("Cat Name: " + name);
        System.out.println("Age: " + age);
        makeSound();
        System.out.println("The factorial of " + age + " is " + factorial(age));
    }
}

public class Task02 {
    public static void main(String[] args) {
        Dog dog = new Dog("Iron", 7);
        dog.displayInfo();
        System.out.println();
        Cat cat = new Cat("Tusk", 5);
        cat.displayInfo();
    }
}
