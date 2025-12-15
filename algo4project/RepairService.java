import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

// Реалізація IServiceManager
// SRP: Відповідає лише за координацію ремонту.
public class RepairService implements IServiceManager {
    private final String name;
    private final List<Mechanic> mechanics = new ArrayList<>();
    // ЗМІНА (DI/DIP): Залежимо від абстракції IPartRepository
    private final IPartRepository partRepository; 
    
    // ЗМІНА (DI): Приймаємо залежність через конструктор
    public RepairService(String name, IPartRepository partRepository) { 
        this.name = name; 
        this.partRepository = partRepository;
    }
    
    @Override
    public void addMechanic(Mechanic mechanic) { 
        mechanics.add(mechanic); 
    }
    
    // Метод додавання запчастин делегується репозиторію
    @Override
    public void addSparePart(SparePart part, int initialStock) { 
        partRepository.addPart(part, initialStock);
    }
    
    @Override
    public RepairJob scheduleRepair(Car car, Customer customer, String problem) {
        RepairJob job = new RepairJob(car, customer, problem);
        System.out.println("📝 Заплановано ремонт: " + job);
        return job;
    }
    
    @Override
    public void assignRepairToMechanic(RepairJob job, Mechanic mechanic, Map<String, Integer> partsNeeded) {
        System.out.println("🛠️ Призначено " + job + " механіку " + mechanic.getName());
        mechanic.repairCar(job.car);
        
        System.out.println("  [Service] Використання запчастин:");
        
        // ЗМІНА: Використання залежності IPartRepository для використання запчастин
        partRepository.useParts(partsNeeded); 
        
        mechanic.finishRepair();
        job.complete();
    }
    
    public String getName() {
        return name;
    }
}