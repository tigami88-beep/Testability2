//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        // Тестовый случай 1: Кредит 100 000 на 12 месяцев под 12% годовых
        System.out.println("Тест 1 (100к, 12 мес, 12%): " + service.calculate(100000, 12, 12));

        // Тестовый случай 2: Кредит 500 000 на 36 месяцев под 15% годовых
        System.out.println("Тест 2 (500к, 36 мес, 15%): " + service.calculate(500000, 15, 36));

        // Тестовый случай 3: Кредит 1 000 000 на 60 месяцев под 10% годовых
        System.out.println("Тест 3 (1М, 60 мес, 10%): " + service.calculate(1000000, 10, 60));
    }
}