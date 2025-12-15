import java.util.HashMap;
import java.util.Map;

// Реалізація IPartRepository. SRP: Відповідає лише за облік наявності запчастин
public class PartInventory implements IPartRepository {
    private final Map<String, SparePart> partsInfo = new HashMap<>(); 
    private final Map<String, Integer> stock = new HashMap<>(); 

    @Override
    public void addPart(SparePart part, int initialStock) {
        partsInfo.put(part.getPartNumber(), part);
        stock.put(part.getPartNumber(), initialStock);
        System.out.printf("[PartInventory] Додано запчастину: %s. Наявність: %d\n", part.getName(), initialStock); 
    }

    @Override
    public void useParts(Map<String, Integer> partsNeeded) {
        for (Map.Entry<String, Integer> entry : partsNeeded.entrySet()) {
            String partNumber = entry.getKey();
            int count = entry.getValue();
            
            if (partsInfo.containsKey(partNumber)) {
                int currentStock = stock.getOrDefault(partNumber, 0);
                SparePart part = partsInfo.get(partNumber);
                
                if (currentStock >= count) {
                    stock.put(partNumber, currentStock - count);
                    System.out.printf("    - Використано %d шт. %s. Залишок: %d\n", count, part, stock.get(partNumber));
                } else {
                     System.out.printf("    - ⚠️ Недостатньо %s на складі. Потрібно %d, в наявності %d.\n", part.getName(), count, currentStock);
                }
            } else {
                System.out.printf("    - ⚠️ Не знайдено запчастини з номером %s.\n", partNumber);
            }
        }
    }

    @Override
    public int getAvailability(String partNumber) {
        return stock.getOrDefault(partNumber, 0);
    }

    @Override
    public SparePart getPartInfo(String partNumber) {
        return partsInfo.get(partNumber);
    }
}