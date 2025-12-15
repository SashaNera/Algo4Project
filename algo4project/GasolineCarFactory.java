// OOP Pattern: Factory Method (Конкретна Фабрика 2)
public class GasolineCarFactory implements CarFactory {
    @Override
    public Car createCar(String brand, String model, int year, double price, double specificValue, String fuelType) {
        // specificString використовується як fuelType
        return new GasolineCar(brand, model, year, price, fuelType);
    }
}