public class MoMoPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.printf("Thanh toan %.2f qua vi MoMo thanh cong.%n", amount);
    }
}