public class Mechanic extends Employee {
    private String specialization;
    private boolean isBusy;

    public Mechanic(String name, double salary, String specialization) {
        super(name, "Механік", salary); // Виклик конструктора батьківського класу
        this.specialization = specialization;
        this.isBusy = false;
    }

    public void repairCar(Car car) {
        if (!isBusy) {
            System.out.printf("  [Механік] Механік %s починає ремонт %s.\n", name, car.getModel());
            this.isBusy = true;
        } else {
            System.out.printf("  [Механік] Механік %s зараз зайнятий.\n", name);
        }
    }

    public void finishRepair() {
        this.isBusy = false;
        System.out.printf("  [Механік] Механік %s завершив ремонт.\n", name);
    }

    public boolean isBusy() {
        return isBusy;
    }

    @Override
    public String toString() {
        String status = isBusy ? "Зайнятий" : "Вільний";
        return String.format("Механік: %s (Спеціалізація: %s) - %s", name, specialization, status);
    }
}