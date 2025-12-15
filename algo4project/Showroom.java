import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

// Showroom тепер залежить від абстракцій (інтерфейсів)
public class Showroom {
    private final String name;
    
    // ЗМІНА (DI): Впроваджуємо інтерфейси
    private final ICarRepository carRepository; 
    private final ISalesService salesService; 
    private final IServiceManager serviceManager; 
    
    private final List<Employee> employees = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    
    // ЗМІНА (DI): Всі залежності впроваджуються через конструктор
    public Showroom(String name, ICarRepository carRepository, ISalesService salesService, IServiceManager serviceManager) {
        this.name = name;
        this.carRepository = carRepository;
        this.salesService = salesService;
        this.serviceManager = serviceManager;
        
        System.out.printf("[Showroom] Автосалон '%s' відкрито.\n", name);
    }

    public void hireEmployee(Employee employee) {
        this.employees.add(employee);
        System.out.printf("[Showroom] Працівника %s найнято.\n", employee.getName());
        if (employee instanceof Mechanic) {
            // Додаємо механіка до сервісного менеджера
            serviceManager.addMechanic((Mechanic) employee); 
        }
    }

    public void registerCustomer(Customer customer) {
        this.customers.add(customer);
        System.out.printf("[Showroom] Клієнта %s зареєстровано.\n", customer.getName());
    }

    public void addCarToInventory(Car car) {
        this.carRepository.addCar(car); // Використовуємо ICarRepository
    }

    // Делегуємо логіку продажу SalesService
    public Contract sellCar(Car car, Customer customer) {
        System.out.printf("\n--- [Showroom] Продаж автомобіля %s клієнту %s... ---\n", car.getModel(), customer.getName());
        return salesService.processSale(car, customer);
    }
    
    // Делегуємо логіку ремонту ServiceManager
    public RepairJob scheduleRepair(Car car, Customer customer, String problem) {
        return serviceManager.scheduleRepair(car, customer, problem);
    }
    
    public void assignRepair(RepairJob job, Mechanic mechanic, Map<String, Integer> partsNeeded) {
        serviceManager.assignRepairToMechanic(job, mechanic, partsNeeded);
    }
    
    // Публічний метод для додавання запчастин
    public void addSparePartToService(SparePart part, int stock) {
        serviceManager.addSparePart(part, stock);
    }

    public void listCarsInStock() {
        System.out.printf("\n--- Інвентар автосалону '%s' (Вартість: $%,.2f) ---\n", this.name, this.getInventoryValue());
        
        // Використовуємо явне приведення для виклику конкретного методу реалізації
        if (carRepository instanceof InMemoryCarRepository) {
            ((InMemoryCarRepository) carRepository).listCars();
        } else {
            System.out.println("Поточний репозиторій не підтримує прямий лістинг.");
        }
        
        System.out.println("-----------------------------------------------------");
    }

    public double getInventoryValue() {
        return this.carRepository.calculateTotalValue();
    }

    public static void main(String[] args) {
        
        System.out.println("==================================================");
        System.out.println("ГОЛОВНА СИСТЕМА АВТОСАЛОНУ (DI та SOLID Демонстрація)");
        System.out.println("==================================================");
        
        // -------------------------------------------------------------------------
        // --- 1. НАЛАШТУВАННЯ ЗАЛЕЖНОСТЕЙ (DI Контейнер Ручної Збірки) ---
        // -------------------------------------------------------------------------
        
        // 1.1. Репозиторії та Леджери (Конкретні реалізації)
        IFinancialLedger financialLedger = new SimpleFinancialLedger(); 
        ICarRepository carRepository = new InMemoryCarRepository();     
        ITaxCalculator taxCalculator = new BasicTaxCalculator();         
        IPartRepository partRepository = new PartInventory();             
        
        // 1.2. Сервіси (Впроваджуємо залежності у їхні конструктори)
        ISalesService salesService = new SalesService(carRepository, financialLedger, taxCalculator); 
        IServiceManager serviceManager = new RepairService("Service Point", partRepository); 

        // 1.3. Головний Контролер (Впроваджуємо всі сервіси/репозиторії у конструктор)
        Showroom mainShowroom = new Showroom("Premium Auto (DI Edition)", carRepository, salesService, serviceManager); 

        // -------------------------------------------------------------------------
        // --- 2. СТВОРЕННЯ СУТНОСТЕЙ ---
        // -------------------------------------------------------------------------
        
        ElectricCar car1 = new ElectricCar("Audi", "e-tron", 2024, 85000.00, 95.0);
        GasolineCar car2 = new GasolineCar("Skoda", "Octavia", 2023, 28000.00, "A95");
        HybridCar car3 = new HybridCar("Toyota", "Prius", 2022, 35000.00, 8.8, "A92");
        
        Mechanic mech1 = new Mechanic("Олег Іванов", 60000.00, "Електрик");
        Customer cust1 = new Customer("Віктор Мороз", "050-111-22-33");
        Employee salesManager = new SalesManager("Анна Петренко", 45000.00); 
        
        // Створення запчастин (БЕЗ логіки наявності - SRP)
        SparePart battery = new SparePart("Високовольтна батарея", "B-9000", 15000.00);
        SparePart fuse = new SparePart("Запобіжник", "F-001", 5.00);
        
        System.out.println("\n--- 3. Наймання та Облік ---");
        
        mainShowroom.hireEmployee(mech1); 
        mainShowroom.hireEmployee(salesManager);
        mainShowroom.registerCustomer(cust1);
        
        // Облік запчастин (через ServiceManager, який делегує PartInventory)
        mainShowroom.addSparePartToService(battery, 5);
        mainShowroom.addSparePartToService(fuse, 200);

        // Облік авто (через ICarRepository)
        mainShowroom.addCarToInventory(car1);
        mainShowroom.addCarToInventory(car3);
        mainShowroom.addCarToInventory(car2);
        mainShowroom.listCarsInStock();
        
        // -------------------------------------------------------------------------
        // --- 4. ПОЄДНАННЯ СИСТЕМ (SalesService) ---
        // -------------------------------------------------------------------------
        
        // Продаж делегується SalesService, який використовує ICarRepository та IFinancialLedger
        Contract contract2 = mainShowroom.sellCar(car2, cust1); 
        
        if (contract2 != null) {
            ((SimpleFinancialLedger) financialLedger).printLedgerStatus();
        }
        
        // -------------------------------------------------------------------------
        // --- 5. СЕРВІС ТА РЕМОНТ (RepairService та IPartRepository) ---
        // -------------------------------------------------------------------------
        
        System.out.println("\n--- 5. Сервісний Центр та Ремонт (DI) ---");
        
        RepairJob repairJob = mainShowroom.scheduleRepair(car1, cust1, "Проблеми із зарядкою");
        
        Map<String, Integer> partsNeeded = new HashMap<>();
        partsNeeded.put("B-9000", 1);
        partsNeeded.put("F-001", 10);
        
        // Призначення ремонту делегується ServiceManager, який використовує IPartRepository
        mainShowroom.assignRepair(repairJob, mech1, partsNeeded);
        
        System.out.println("\n--- 6. Загальна Інформація ---");
        System.out.println(cust1);
        System.out.println("  Авто у власності клієнта: " + cust1.getCarsOwned());
        System.out.println(mech1);
    }
}