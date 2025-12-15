// Реалізація інтерфейсу IFinancialLedger (залежність від абстракції)
// SRP: Відповідає лише за облік доходу.
public class SimpleFinancialLedger implements IFinancialLedger {

    private double totalIncome;

    public SimpleFinancialLedger() {
        this.totalIncome = 0.0;
    }

    // Реєстрація платежу
    @Override
    public void registerPayment(double amount) {
        totalIncome += amount;
        System.out.println("  [Ledger] Оплата зареєстрована: " + amount + " грн. Поточний дохід: " + totalIncome + " грн.");
    }
    
    // Метод calculateTax() видалено згідно з SRP.

    @Override
    public double getTotalIncome() {
        return totalIncome;
    }
    
    // Додаємо метод для демонстрації
    public void printLedgerStatus() {
        System.out.printf("💰 Загальний дохід (Ledger): %,.2f грн.\n", totalIncome);
    }
}