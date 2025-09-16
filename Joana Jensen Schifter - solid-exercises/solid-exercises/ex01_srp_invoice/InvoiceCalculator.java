import java.util.List;

class InvoiceCalculator {
    public double calculeTotal(List<Double> items, double tax) {
        double sum = 0;
        for (Double i : items) sum += i;
        return sum * (1 + tax);
    }
}
