// OOP Pattern: Factory Method (Абстрактна Фабрика)
// SOLID Principle: OCP (Open/Closed Principle) - дозволяє додавати нові типи 
// автомобілів (продуктів) через нові фабрики, не змінюючи код, що їх використовує.
public interface CarFactory {
    Car createCar(String brand, String model, int year, double price, double specificValue, String specificString);
}