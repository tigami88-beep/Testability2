public class CreditPaymentService {


    public int calculate(double loanAmountSum, double annualInterestRate, int loanTermMonths) {
        // Переводим годовую ставку в месячную десятичную дробь
        // (например, 12% -> 0.12 / 12 = 0.01)
        double monthlyInterestRate = annualInterestRate / 12 / 100;

        // Вычисляем (1 + i)^n
        double factor = Math.pow(1 + monthlyInterestRate, loanTermMonths);

        // Применяем формулу аннуитетного платежа
        double monthlyPayment = loanAmountSum * (monthlyInterestRate * factor) / (factor - 1);

        // Возвращаем результат, приведенный к целому числу
        return (int) monthlyPayment;
    }
}