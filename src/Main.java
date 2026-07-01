//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        int amount = 1_000_000;
        double rate = 9.99;

        int payment1 = service.calculate(amount, 12, rate);
        int payment2 = service.calculate(amount, 24, rate);
        int payment3 = service.calculate(amount, 36, rate);
        System.out.println(payment1);
        System.out.println(payment2);
        System.out.println(payment3);
    }
}