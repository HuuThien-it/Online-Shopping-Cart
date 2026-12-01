package checkout.strategy;

/** ConcreteStrategy: does not discount. */
public final class NoDiscountStrategy implements DiscountStrategy {
    @Override public long afterDiscount(long total) {
        if (total < 0) throw new IllegalArgumentException("Negative total");
        return total;
    }
    @Override public String name() { return "Khong giam gia"; }
}
