public class CreditPaymentService {
    public int calculate(int amount, int months, double annualRate) {
        double monthlyRate = annualRate / 12 / 100;
        double annuityCoefficient =
                (monthlyRate * Math.pow(1 + monthlyRate, months)) /
                        (Math.pow(1 + monthlyRate, months) - 1);
        double payment = amount * annuityCoefficient;
        return (int) payment;
    }
}
