// OOP Pattern: Strategy (Конкретна Стратегія 2)
// SOLID Principle: OCP (Open/Closed Principle) - ми можемо додати новий
// калькулятор без зміни існуючих класів (наприклад, SalesService).
public class LuxuryTaxCalculator implements ITaxCalculator {
    
    private static final double LUXURY_THRESHOLD = 50000.0;
    private static final double LUXURY_RATE = 0.05; // Додатковий податок 5%
    
    @Override
    public double calculateTax(double income, double baseRate) {
        double baseTax = income * baseRate;
        double luxuryTax = 0.0;
        
        if (income > LUXURY_THRESHOLD) {
            luxuryTax = (income - LUXURY_THRESHOLD) * LUXURY_RATE;
            System.out.printf("  [Tax] Додано податок на розкіш (%.0f%%) за перевищення $%,.2f: $%,.2f\\n", 
                              LUXURY_RATE * 100, LUXURY_THRESHOLD, luxuryTax);
        }
        
        double totalTax = baseTax + luxuryTax;
        
        System.out.printf("  [Tax] Базовий податок: $%,.2f. Загальний податок: $%,.2f\\n", baseTax, totalTax);
        return totalTax;
    }
}