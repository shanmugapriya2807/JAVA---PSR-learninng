
import java.util.Scanner;

// Parent Class
class Employee {

    private String name;
    private String id;
    private double basicSalary;

    // Constructor
    Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.basicSalary = salary;
    }

    // Getter Methods
    String getName() {
        return name;
    }

    String getId() {
        return id;
    }

    double getBasicSalary() {
        return basicSalary;
    }

    // Salary Calculation
    double calculateSalary() {
        return basicSalary;
    }
}

// Child Class
class Developer extends Employee {

    protected double allowance;

    Developer(String name, String id, double salary, double allowance) {

        super(name, id, salary);
        this.allowance = allowance;
    }

    // Method Overriding
    @Override
    double calculateSalary() {
        return getBasicSalary() + allowance;
    }
}

// Java Developer Class
class JavaDeveloper extends Developer {

    private String skill;
    private double bonus;

    JavaDeveloper(String name, String id, double salary,
                  double allowance, String skill, double bonus) {

        super(name, id, salary, allowance);

        this.skill = skill;
        this.bonus = bonus;
    }

    void display() {

        System.out.println("\nEmployee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)allowance);
        System.out.println("Skill Level: " + skill);
        System.out.println("Java Bonus: " + (int)bonus);

        double total = calculateSalary() + bonus;

        System.out.println("Total Salary: " + (int)total);
    }
}

// Python Developer Class
class PythonDeveloper extends Developer {

    private double bonus;

    PythonDeveloper(String name, String id, double salary,
                    double allowance, double bonus) {

        super(name, id, salary, allowance);
        this.bonus = bonus;
    }

    void display() {

        System.out.println("\nEmployee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Technical Allowance: " + (int)allowance);
        System.out.println("Python Bonus: " + (int)bonus);

        double total = calculateSalary() + bonus;

        System.out.println("Total Salary: " + (int)total);
    }
}

// Manager Class
class Manager extends Employee {

    private double managementAllowance;

    Manager(String name, String id, double salary, double allowance) {

        super(name, id, salary);
        this.managementAllowance = allowance;
    }

    void display() {

        System.out.println("\nEmployee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + (int)getBasicSalary());
        System.out.println("Management Allowance: " + (int)managementAllowance);

        double total = getBasicSalary() + managementAllowance;

        System.out.println("Total Salary: " + (int)total);
    }
}

// Main Class
public class EmployeeSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get Employee Role
        System.out.println("Enter Employee Role:");
        String role = sc.nextLine().trim();

        // Java Developer
        if (role.equalsIgnoreCase("JavaDeveloper")) {

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine().trim();

            System.out.println("Enter Employee ID:");
            String id = sc.nextLine().trim();

            System.out.println("Enter Basic Salary:");
            double salary = sc.nextDouble();

            System.out.println("Enter Technical Allowance:");
            double allowance = sc.nextDouble();

            sc.nextLine();

            System.out.println("Enter Skill Level:");
            String skill = sc.nextLine().trim();

            System.out.println("Enter Java Bonus:");
            double bonus = sc.nextDouble();

            if (name.isEmpty() || id.isEmpty() ||
                skill.isEmpty() || salary < 10000 ||
                salary > 500000 || allowance < 0 ||
                bonus < 0 || bonus > 50000) {

                System.out.println("Invalid Input");
            }
            else {

                JavaDeveloper j = new JavaDeveloper(
                    name, id, salary, allowance, skill, bonus
                );

                j.display();
            }
        }

        // Python Developer
        else if (role.equalsIgnoreCase("PythonDeveloper")) {

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine().trim();

            System.out.println("Enter Employee ID:");
            String id = sc.nextLine().trim();

            System.out.println("Enter Basic Salary:");
            double salary = sc.nextDouble();

            System.out.println("Enter Technical Allowance:");
            double allowance = sc.nextDouble();

            System.out.println("Enter Python Bonus:");
            double bonus = sc.nextDouble();

            if (name.isEmpty() || id.isEmpty() ||
                salary < 10000 || salary > 500000 ||
                allowance < 0 || bonus < 0 ||
                bonus > 50000) {

                System.out.println("Invalid Input");
            }
            else {

                PythonDeveloper p = new PythonDeveloper(
                    name, id, salary, allowance, bonus
                );

                p.display();
            }
        }

        // Manager
        else if (role.equalsIgnoreCase("Manager")) {

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine().trim();

            System.out.println("Enter Employee ID:");
            String id = sc.nextLine().trim();

            System.out.println("Enter Basic Salary:");
            double salary = sc.nextDouble();

            System.out.println("Enter Management Allowance:");
            double allowance = sc.nextDouble();

            if (name.isEmpty() || id.isEmpty() ||
                salary < 10000 || salary > 500000 ||
                allowance < 0) {

                System.out.println("Invalid Input");
            }
            else {

                Manager m = new Manager(
                    name, id, salary, allowance
                );

                m.display();
            }
        }

        // Invalid Role
        else {

            System.out.println("Invalid Role");
        }

        sc.close();
    }
}
