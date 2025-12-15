public interface IFinancialLedger {
    void registerPayment(double amount);
    double getTotalIncome();
}