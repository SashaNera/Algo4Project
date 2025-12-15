// OOP Pattern: Factory Method (Конкретна Фабрика 3)
public class HybridCarFactory implements CarFactory {
    @Override
    public Car createCar(String brand, String model, int year, double price, double batteryCapacity, String fuelType) {
        // specificValue - batteryCapacity, specificString - fuelType
        return new HybridCar(brand, model, year, price, batteryCapacity, fuelType);
    }
}