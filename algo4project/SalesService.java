// Сервісний шар: відповідає за повний процес продажу
// OOP Pattern: Strategy (Контекст), SOLID Principle: DIP (Dependency Inversion)
public class SalesService implements ISalesService { // ISalesService - припускаємо, що існує
    
    // Залежності, впроваджені через конструктор (DI)
    private final ICarRepository carRepository;
    private final IFinancialLedger financialLedger;
    private final ITaxCalculator taxCalculator; // Залежність від інтерфейсу Strategy

    // DI: Приймаємо інтерфейси, а не конкретні класи
    public SalesService(ICarRepository carRepository, IFinancialLedger financialLedger, ITaxCalculator taxCalculator) {
        this.carRepository = carRepository;
        this.financialLedger = financialLedger;
        this.taxCalculator = taxCalculator;
    }
    
    // Припускаємо, що існує інтерфейс ISalesService
    @Override
    public Contract processSale(Car car, Customer customer) {
        System.out.println("\n--- [SalesService] Початок Продажу ---");
        
        Contract contract = new Contract(customer, financialLedger, car.getPrice()); 
        
        try {
            // Видаляємо авто з інвентарю
            carRepository.removeCar(car); 
            
            // Фіксація контракту та платежу
            contract.sign();
            
            // Оновлення клієнта
            customer.buyCar(car);
            
            System.out.println("--- [SalesService] Продаж Успішно Завершено ---");
            
            // ВИКОРИСТАННЯ ПАТЕРНУ СТРАТЕГІЯ:
            // SalesService використовує наданий ITaxCalculator, не знаючи,
            // чи це BasicTaxCalculator, чи LuxuryTaxCalculator.
            double taxRate = (car.getPrice() > 50000) ? 0.25 : 0.20; // Вибір ставки
            double totalTax = taxCalculator.calculateTax(car.getPrice(), taxRate);
            
            System.out.printf("  [SalesService] Розрахований податок: $%,.2f\\n", totalTax);
            
            return contract;
            
        } catch (Exception e) {
            System.err.println("❌ Помилка при продажу: " + e.getMessage());
            contract.cancel();
            return null;
        }
    }
}