class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void speak() {
        System.out.println("An animal makes a sound.");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    public void speak() {
        System.out.println(name + " barks.");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    public void speak() {
        System.out.println(name + " meows.");
    }
}

public class Task07 {
    public static void main(String[] args) {
        Animal nxtAnimal = new Animal("Generic Animal");
        Dog nxtDog = new Dog("Buddy");
        Cat nxtCat = new Cat("Whiskers");
        nxtAnimal.speak();
        nxtDog.speak();
        nxtCat.speak();
    }
}
