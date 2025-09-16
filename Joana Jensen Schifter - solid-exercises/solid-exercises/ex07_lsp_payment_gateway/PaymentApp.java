interface PaymentProcessor {
    PaymentResult charge(double amount);
}

class PaymentResult {
    final boolean success;
    final String authCode;

    PaymentResult(boolean success, String authCode) {
        this.success = success;
        this.authCode = authCode;
    }
}

class StandardPaymentGateway implements PaymentGateway {
    @Override
    public PaymentResult charge(double amount) {
        String authCode = "AUTH-" + System.currentTimeMillis();
        return new PaymentResult(true, authCode); // pós-condição preservada
    }
}

class FreeTrialPaymentProcessor implements FreeTrialPaymentProcessors {
    @Override
    public PaymentResult charge(double amount) {
        return new PaymentResult(true, "TRIAL"); // authCode fixo ou definido pelo contrato
    }
}

public class PaymentApp {
    public static void main(String[] args) {
        PaymentProcessor standard = (PaymentProcessor) new StandardPaymentGateway();
        PaymentProcessor trial = (PaymentProcessor) new FreeTrialPaymentProcessor();

        PaymentResult r1 = standard.charge(1000);
        PaymentResult r2 = trial.charge(0);

        printResult(r1);
        printResult(r2);
    }

    static void printResult(PaymentResult r) {
        System.out.println("Success: " + r.success + ", AuthCode: " + r.authCode);
    }
}
