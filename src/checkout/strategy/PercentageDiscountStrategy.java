package checkout.strategy;

/** ConcreteStrategy: percentage from 0 to 100; integer-VND, rounded half up. */
public final class PercentageDiscountStrategy implements DiscountStrategy {
    private final int percent;
    public PercentageDiscountStrategy(int percent) {
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("Invalid percent");
        this.percent = percent;
    }
    @Override public long afterDiscount(long total) {
        if (total < 0) throw new IllegalArgumentException("Negative total");
        long discount = java.math.BigDecimal.valueOf(total)
                .multiply(java.math.BigDecimal.valueOf(percent))
                .divide(java.math.BigDecimal.valueOf(100), 0, java.math.RoundingMode.HALF_UP)
                .longValueExact();
        return total - discount;
    }
    @Override public String name() { return "Giam " + percent + "%"; }
}
