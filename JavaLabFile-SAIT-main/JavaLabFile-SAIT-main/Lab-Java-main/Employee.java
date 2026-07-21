import java.util.Scanner;

class Employee {
    double basicSalary;
    double grossSalary;

    void calculateGrossSalary() {
        grossSalary = basicSalary + (0.20 * basicSalary) + (0.10 * basicSalary);
    }

    void display() {
        System.out.println("Basic Salary = " + basicSalary);
        System.out.println("Gross Salary = " + grossSalary);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Enter Basic Salary: ");
        emp.basicSalary = sc.nextDouble();

        emp.calculateGrossSalary();
        emp.display();

        sc.close();
    }
}