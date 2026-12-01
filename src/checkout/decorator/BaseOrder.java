package checkout.decorator;

import cart.ShoppingCart;

import java.util.Objects;

/** ConcreteComponent (Decorator): base order backed by the cart. */
public final class BaseOrder implements OrderPrice {
    private final ShoppingCart cart;

    public BaseOrder(ShoppingCart cart) { this.cart = Objects.requireNonNull(cart); }
    @Override public long total() { return cart.total(); }
    @Override public String description() { return "Don hang"; }
}
