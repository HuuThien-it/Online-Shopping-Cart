package checkout.decorator;

/** New optional service illustrating OCP: no ShoppingCart changes required. */
public final class ExtendedWarrantyDecorator extends OrderDecorator {
    public ExtendedWarrantyDecorator(OrderPrice order) { super(order); }
    @Override protected long serviceFee() { return 80_000L; }
    @Override protected String serviceName() { return "Bao hanh mo rong"; }
}
