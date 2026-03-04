class Employee {
    protected String name;
    protected int employeeId;
    protected double salary;

    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public int countVowels(String str) {
        str = str.toLowerCase();
        int count = 0;
        String vowels = "aeiou";
        for (int i = 0; i < str.length(); i++) {
            if (vowels.indexOf(str.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }
}

class Manager extends Employee {
    private String department;

    public Manager(String name, int employeeId, double salary, String department) {
        super(name, employeeId, salary);
        this.department = department;
    }

    public void displayInfo() {
        System.out.println("Manager Information:");
        System.out.println("Name: " + name + " and It contains " + countVowels(name) + " vowels.");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: $" + salary);
        System.out.println("Department: " + department);
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, int employeeId, double salary, String programmingLanguage) {
        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public void displayInfo() {
        System.out.println("Developer Information:");
        System.out.println("Name: " + name + " and It contains " + countVowels(name) + " vowels.");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: $" + salary);
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

public class Task04 {
    public static void main(String[] args) {
        Manager manager = new Manager("Sasuke", 101, 80000.0, "HR");
        manager.displayInfo();
        System.out.println();
        Developer developer = new Developer("Naruto", 201, 70000.0, "Java");
        developer.displayInfo();
    }
}
