import java.util.HashMap;
import java.util.Map;

interface DiscountPolicy {
    double apply(double amount);
}

class BlackFridayDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount * 0.3;
    }
}

class Coupon10Discount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount * 0.1;
    }
}

class VIPDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount * 0.2;
    }
}


class DiscountPolicyResolver {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();

    void register(String type, DiscountPolicy policy) {
        policies.put(type, policy);
    }

    DiscountPolicy resolve(String type) {
        return policies.getOrDefault(type, amount -> 0);
    }
}

class DiscountCalculator {
    private final DiscountPolicyResolver resolver;

    DiscountCalculator(DiscountPolicyResolver resolver) {
        this.resolver = resolver;
    }

    double calc(String type, double amount) {
        return resolver.resolve(type).apply(amount);
    }
}

