// OOP Pattern: Factory Method (Конкретна Фабрика 1)
public class ElectricCarFactory implements CarFactory {
    @Override
    public Car createCar(String brand, String model, int year, double price, double batteryCapacity, String specificString) {
        // specificValue використовується як batteryCapacity
        return new ElectricCar(brand, model, year, price, batteryCapacity);
    }
}