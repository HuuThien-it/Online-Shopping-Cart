package checkout.decorator;

/** Component (Decorator): an order with a total price and a description. */
public interface OrderPrice {
    long total();
    String description();
}
