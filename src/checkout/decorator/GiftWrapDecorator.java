package checkout.decorator;

/** ConcreteDecorator: gift wrapping costs 20,000 VND. */
public final class GiftWrapDecorator extends OrderDecorator {
    public GiftWrapDecorator(OrderPrice order) { super(order); }
    @Override protected long serviceFee() { return 20_000L; }
    @Override protected String serviceName() { return "Goi qua"; }
}
