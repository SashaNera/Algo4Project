import java.util.Map;

public interface IServiceManager {
    void addMechanic(Mechanic mechanic);
    RepairJob scheduleRepair(Car car, Customer customer, String problem);
    void assignRepairToMechanic(RepairJob job, Mechanic mechanic, Map<String, Integer> partsNeeded);
    void addSparePart(SparePart part, int initialStock);
}