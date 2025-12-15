import java.util.ArrayList;
import java.util.List;

// Реалізація інтерфейсу ICarRepository (залежність від абстракції)
public class InMemoryCarRepository implements ICarRepository {
    private final List<Car> cars = new ArrayList<>();
    
    @Override
    public void addCar(Car car) { 
        cars.add(car); 
        System.out.println("  [CarRepo] Додано: " + car.getModel());
    }
    
    @Override
    public void removeCar(Car car) { 
        if (!cars.remove(car)) {
            System.out.println("  [CarRepo] ⚠️ Помилка: Авто " + car.getModel() + " не знайдено в інвентарі.");
        } else {
             System.out.println("  [CarRepo] Видалено: " + car.getModel());
        }
    }
    
    @Override
    public List<Car> getAllCars() { 
        return new ArrayList<>(cars);
    }
    
    @Override
    public double calculateTotalValue() {
        double total = 0.0;
        for (Car car : cars) {
            total += car.getPrice();
        }
        return total;
    }
    
    // Залишимо цей метод для демонстрації в Showroom
    public void listCars() { 
        if (cars.isEmpty()) {
            System.out.println("Склад порожній.");
            return;
        }
        for (Car car : cars) {
            System.out.println("  - " + car);
        }
    }
}