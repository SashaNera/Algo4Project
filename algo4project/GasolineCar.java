public class GasolineCar extends Car {
    private String fuelType;

    public GasolineCar(String brand, String model, int year, double price, String fuelType) {
        super(brand, model, year, price); // ВИПРАВЛЕНО
        this.fuelType = fuelType;
    }

    public void refuel() {
        System.out.println("⛽ " + getBrand() + " заправляється паливом типу " + fuelType + ".");
    }

    @Override
    public void drive() {
        System.out.println("🔥 Бензиновий " + getBrand() + " " + getModel() + " реве мотором і рушає вперед!");
    }
}