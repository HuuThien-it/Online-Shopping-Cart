package checkout;

import checkout.decorator.OrderPrice;
import checkout.strategy.DiscountStrategy;

import java.util.Objects;

/** Context (Strategy): policy can be replaced while the client is running. */
public final class CheckoutService {
    private final OrderPrice order;
    private DiscountStrategy strategy;

    public CheckoutService(OrderPrice order, DiscountStrategy strategy) {
        this.order = Objects.requireNonNull(order, "order");
        this.strategy = Objects.requireNonNull(strategy, "strategy");
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy");
    }

    public String discountDescription() { return strategy.name(); }
    public long amountBeforeDiscount() { return order.total(); }
    public long finalAmount() { return strategy.afterDiscount(order.total()); }
    public long discountAmount() { return amountBeforeDiscount() - finalAmount(); }
}
