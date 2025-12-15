import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String phone;
    private List<Car> carsOwned; 

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.carsOwned = new ArrayList<>(); 
    }

    public void buyCar(Car car) {
        this.carsOwned.add(car);
        System.out.printf("  [Клієнт] Клієнт %s купив %s.\n", name, car.getModel());
    }

    public String getName() {
        return name;
    }
    
    public List<Car> getCarsOwned() { 
        return carsOwned;
    }

    @Override
    public String toString() {
        return String.format("Клієнт: %s (Телефон: %s)", name, phone);
    }
}