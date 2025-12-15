public class Employee {
    protected String name;
    protected String position;
    protected double salary;

    public Employee(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }
    
    public String getName() {
        return name;
    }
    
    public String getInfo() {
        return name + " (" + position + ")";
    }
    
    public double calculateSalary(double hoursWorked) {
        return this.salary;
    }

    @Override
    public String toString() {
        return name + " (" + position + ")";
    }
}