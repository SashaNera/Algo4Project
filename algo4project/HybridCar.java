public class HybridCar extends Car {
    private double batteryCapacity;
    private String fuelType;
    private String mode; // electric або gasoline

    public HybridCar(String brand, String model, int year, double price, double batteryCapacity, String fuelType) {
        super(brand, model, year, price); // ВИПРАВЛЕНО
        this.batteryCapacity = batteryCapacity;
        this.fuelType = fuelType;
        this.mode = "electric"; // Початковий режим
    }

    public void switchMode() {
        if (mode.equals("electric")) {
            mode = "gasoline";
        } else {
            mode = "electric";
        }
        System.out.println("🔄 " + getBrand() + " перемикається в режим " + mode + ".");
    }

    @Override
    public void drive() {
        if (mode.equals("electric")) {
            System.out.println("⚡ " + getBrand() + " " + getModel() + " їде на електриці.");
        } else {
            System.out.println("⛽ " + getBrand() + " " + getModel() + " їде на бензині.");
        }
    }
}