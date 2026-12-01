package checkout.strategy;

/** Strategy: apply a discount to the decorated order price. */
public interface DiscountStrategy {
    long afterDiscount(long total);
    String name();
}
