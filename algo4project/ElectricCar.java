public class ElectricCar extends Car {
    private double batteryCapacity; // кВт·год

    public ElectricCar(String brand, String model, int year, double price, double batteryCapacity) {
        super(brand, model, year, price); // ВИПРАВЛЕНО
        this.batteryCapacity = batteryCapacity;
    }

    public void charge() {
        System.out.println("🔋 " + getBrand() + " заряджається. Ємність батареї: " + batteryCapacity + " кВт·год.");
    }

    @Override
    public void drive() {
        System.out.println("⚡ Електромобіль " + getBrand() + " " + getModel() + " рухається безшумно.");
    }
}