// У вашому SalesManager.java
public class SalesManager extends Employee {
    // ...
    public SalesManager(String name, double salary) {
        // ВИПРАВЛЕННЯ: Employee вимагає (String name, String position, double salary)
        super(name, "Менеджер з продажів", salary); 
        // ...
    }
}