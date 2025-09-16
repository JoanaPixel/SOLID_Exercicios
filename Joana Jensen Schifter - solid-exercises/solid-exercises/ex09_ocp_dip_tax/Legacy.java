interface TaxPolicy {
    double calculate(double base);
}

class BrazilTaxPolicy implements TaxPolicy {
    public double calculate(double base) {
        return base * 0.18 + base * 0.09;
    }
}

class USATaxPolicy implements TaxPolicy {
    public double calculate(double base) {
        return base * 0.07;
    }
}

class GermanyTaxPolicy implements TaxPolicy {
    public double calculate(double base) {
        return base * 0.19;
    }
}
