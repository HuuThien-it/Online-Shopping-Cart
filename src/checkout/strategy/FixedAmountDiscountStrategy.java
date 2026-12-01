package checkout.strategy;

import checkout.Money;

/** ConcreteStrategy: fixed discount only when the order reaches a threshold. */
public final class FixedAmountDiscountStrategy implements DiscountStrategy {
    private final long amount;
    private final long minimumOrder;

    public FixedAmountDiscountStrategy(long amount, long minimumOrder) {
        if (amount < 0 || minimumOrder < 0) throw new IllegalArgumentException("Negative values");
        this.amount = amount;
        this.minimumOrder = minimumOrder;
    }

    @Override public long afterDiscount(long total) {
        if (total < 0) throw new IllegalArgumentException("Negative total");
        if (total < minimumOrder) return total;
        return Math.max(0L, total - amount);
    }
    @Override public String name() {
        return "Giam truc tiep " + Money.format(amount) + " (don tu "
                + Money.format(minimumOrder) + ")";
    }
}
