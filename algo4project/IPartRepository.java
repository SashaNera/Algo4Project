import java.util.Map;

public interface IPartRepository {
    void addPart(SparePart part, int initialStock);
    void useParts(Map<String, Integer> partsNeeded);
    int getAvailability(String partNumber);
    SparePart getPartInfo(String partNumber);
}