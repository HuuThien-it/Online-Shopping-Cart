package checkout.decorator;

/** ConcreteDecorator: express delivery costs 30,000 VND. */
public final class ExpressDeliveryDecorator extends OrderDecorator {
    public ExpressDeliveryDecorator(OrderPrice order) { super(order); }
    @Override protected long serviceFee() { return 30_000L; }
    @Override protected String serviceName() { return "Giao hoa toc"; }
}
