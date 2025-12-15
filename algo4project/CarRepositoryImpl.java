import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Клас, що реалізує ICarRepository (для DIP)
public class CarRepositoryImpl implements ICarRepository {

    // SOLID Principle: SRP - відповідає лише за зберігання та керування об'єктами Car.
    private final List<Car> cars = new ArrayList<>();

    @Override
    public void addCar(Car car) {
        cars.add(car);
        System.out.println("  [Repository] Додано: " + car.getModel());
    }

    @Override
    public void removeCar(Car car) {
        boolean removed = cars.remove(car);
        if (removed) {
            System.out.println("  [Repository] Видалено: " + car.getModel());
        } else {
            throw new RuntimeException("Автомобіль " + car.getModel() + " не знайдено в інвентарі.");
        }
    }

    @Override
    public List<Car> getAllCars() {
        return new ArrayList<>(cars); // Повертаємо копію для інкапсуляції
    }

    @Override
    public double calculateTotalValue() {
        return cars.stream().mapToDouble(Car::getPrice).sum();
    }

    public List<Car> getElectricCars() {
        return cars.stream()
                   .filter(c -> c instanceof ElectricCar)
                   .collect(Collectors.toList());
    }
}