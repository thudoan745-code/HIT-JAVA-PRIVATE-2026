public class BankPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.printf("Thanh toan %.2f qua chuyen khoan ngan hang thanh cong.%n", amount);
    }
}