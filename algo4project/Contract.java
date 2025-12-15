public class Contract {

    public Customer customer; 
    // ЗМІНА (DI/DIP): Залежимо від інтерфейсу
    public IFinancialLedger financialLedger; 
    public double amount;
    public boolean signed;

    // ЗМІНА (DI): Приймаємо інтерфейс через конструктор
    public Contract(Customer customer, IFinancialLedger financialLedger, double amount) { 
        this.customer = customer;
        this.financialLedger = financialLedger;
        this.amount = amount;
        this.signed = false;
    }

    public void sign() {
        if (!signed) {
            signed = true;
            financialLedger.registerPayment(amount); 
            System.out.println("✅ Контракт на суму " + amount + " грн. підписано клієнтом: " + customer.getName());
        } else {
            System.out.println("⚠️ Контракт уже підписаний!");
        }
    }

    public void cancel() {
        if (signed) {
            signed = false;
            System.out.println("❌ Контракт скасовано клієнтом: " + customer.getName());
        } else {
            System.out.println("🚫 Неможливо скасувати непідписаний контракт.");
        }
    }

    public boolean isSigned() {
        return signed;
    }
}