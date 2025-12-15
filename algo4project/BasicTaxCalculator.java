public class BasicTaxCalculator implements ITaxCalculator {
    // Впровадження SRP: відповідає лише за розрахунок
    @Override
    public double calculateTax(double income, double rate) {
        if (rate >= 0.0 && rate <= 1.0) {
            double tax = income * rate;
            System.out.println("  [Tax] Податок розраховано за ставкою " + (rate * 100) + "%: " + tax + " грн.");
            return tax;
        } else {
            System.out.println("  [Tax] Помилка: Ставка податку має бути від 0.0 до 1.0.");
            return 0.0;
        }
    }
}