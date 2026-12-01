package checkout.decorator;

/** ConcreteDecorator: optional accidental-damage insurance costs 50,000 VND. */
public final class InsuranceDecorator extends OrderDecorator {
    public InsuranceDecorator(OrderPrice order) { super(order); }
    @Override protected long serviceFee() { return 50_000L; }
    @Override protected String serviceName() { return "Bao hiem roi vo"; }
}
