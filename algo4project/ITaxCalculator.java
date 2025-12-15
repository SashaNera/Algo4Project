// OOP Pattern: Strategy (Інтерфейс Стратегії)
// SOLID Principle: DIP (Dependency Inversion Principle)
public interface ITaxCalculator {
    /**
     * Розраховує податок на основі доходу та ставки.
     * @param income Сума для оподаткування.
     * @param rate Ставка податку (0.0 до 1.0).
     * @return Розрахована сума податку.
     */
    double calculateTax(double income, double rate);
}