package checkout.strategy;

/** New ConcreteStrategy illustrating OCP: VIP members receive a percent discount. */
public final class VipDiscountStrategy implements DiscountStrategy {
    private final String tier;
    private final PercentageDiscountStrategy delegate;
    public VipDiscountStrategy(String tier, int percent) {
        if (tier == null || tier.isBlank()) throw new IllegalArgumentException("VIP tier required");
        this.tier = tier;
        delegate = new PercentageDiscountStrategy(percent);
    }
    @Override public long afterDiscount(long total) { return delegate.afterDiscount(total); }
    @Override public String name() { return "Thanh vien VIP " + tier; }
}
