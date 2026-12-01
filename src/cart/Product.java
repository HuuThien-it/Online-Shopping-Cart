package cart;

import java.util.Objects;
import java.util.Iterator;
import java.util.Collections;

/** Leaf (Composite): a single product. Prices are integer VND. */
public final class Product implements CartComponent {
    private final String productName;
    private final long unitPrice;

    public Product(String name, long price) {
        this.productName = Objects.requireNonNull(name, "name");
        if (name.isBlank()) throw new IllegalArgumentException("Product name is blank");
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.unitPrice = price;
    }

    @Override public String name() { return productName; }
    @Override public long price() { return unitPrice; }
    @Override public Iterator<CartComponent> childIterator() { return Collections.emptyIterator(); }
}
