import java.util.List;

public interface ICarRepository {
    void addCar(Car car);
    void removeCar(Car car);
    List<Car> getAllCars();
    double calculateTotalValue();
}