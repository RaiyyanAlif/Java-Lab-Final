class Employee {
    public void calculateSalary() {
        System.out.println("Calculating salary for employee...");
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Full-time employee salary: " + monthlySalary);
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Part-time employee salary: " + (hourlyRate * hoursWorked));
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee(5000);
        Employee emp2 = new PartTimeEmployee(20, 100);

        emp1.calculateSalary();
        emp2.calculateSalary();
    }
}
