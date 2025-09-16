public interface PaymentGateway {
    PaymentResult charge(double amount);
}
