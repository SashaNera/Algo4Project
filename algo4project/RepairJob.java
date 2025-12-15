public class RepairJob {
    public final Car car;
    public final Customer customer;
    public final String problemDescription;
    private boolean isCompleted;

    public RepairJob(Car car, Customer customer, String problemDescription) {
        this.car = car;
        this.customer = customer;
        this.problemDescription = problemDescription;
        this.isCompleted = false;
    }
    
    public void complete() {
        this.isCompleted = true;
        System.out.println("✅ Ремонт " + this + " завершено.");
    }

    @Override
    public String toString() {
        return String.format("Ремонт %s для %s (Проблема: %s)", car.getModel(), customer.getName(), problemDescription);
    }
}