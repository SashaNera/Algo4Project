// SOLID Principle: LSP (Liskov Substitution Principle) - Всі нащадки
// (ElectricCar, GasolineCar, HybridCar) можуть використовуватися замість Car,
// оскільки вони перевизначають drive() без зміни базової логіки.
public abstract class Car { 
    private String brand;
    private String model;
    private int year;
    private double price;

    public Car(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getModel() {
        return model;
    }
    
    public String getBrand() {
        return brand;
    }

    // ЗМІНА: Метод drive() зроблено абстрактним, щоб змусити нащадків
    // реалізувати свою специфічну поведінку.
    public abstract void drive();

    @Override
    public String toString() {
        return String.format("%s %s (%d) - $%,.2f", brand, model, year, price);
    }
}