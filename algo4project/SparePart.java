public class SparePart {
    private String name;
    private String partNumber;
    private double price;
    // ВИДАЛЕНО: availability
    
    // ВИПРАВЛЕНО: Конструктор тепер приймає 3 аргументи
    public SparePart(String name, String partNumber, double price) {
        this.name = name;
        this.partNumber = partNumber;
        this.price = price;
    }
    
    // ВИДАЛЕНО: getAvailability() та usePart(int count)
    
    public String getName() { 
        return name; 
    }
    
    public String getPartNumber() { 
        return partNumber; 
    }
    
    public double getPrice() {
        return price;
    }
    
    @Override
    public String toString() { 
        return name + " (" + partNumber + ")"; 
    }
}