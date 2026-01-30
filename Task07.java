class Student {
    String name;
    int age;
    String grade;
    
    Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println();
    }
}

public class Task07 {
    public static void main(String[] args) {
        Student s1 = new Student("Nabil", 23, "A-");
        Student s2 = new Student("Gilman", 24, "A+");
        Student s3 = new Student("Ahsan", 22, "A");
        
        System.out.println("Student 1:");
        s1.display();
        
        System.out.println("Student 2:");
        s2.display();
        
        System.out.println("Student 3:");
        s3.display();
    }
}
