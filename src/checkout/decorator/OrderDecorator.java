package checkout.decorator;

import java.util.Objects;

/** Decorator: wraps another OrderPrice; fees accumulate independently of order. */
public abstract class OrderDecorator implements OrderPrice {
    protected final OrderPrice wrapped;

    protected OrderDecorator(OrderPrice wrapped) {
        this.wrapped = Objects.requireNonNull(wrapped, "wrapped order");
    }

    protected abstract long serviceFee();
    protected abstract String serviceName();

    @Override public final long total() {
        return Math.addExact(wrapped.total(), serviceFee());
    }

    @Override public final String description() {
        return wrapped.description() + " + " + serviceName();
    }
}
