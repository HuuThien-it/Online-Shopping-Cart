package cart;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/** ConcreteAggregate (Iterator). Stores roots; does not depend on pricing policies. */
public final class ShoppingCart implements Iterable<CartLine> {
    private final List<CartComponent> items = new ArrayList<>();

    public void add(CartComponent item) {
        items.add(Objects.requireNonNull(item, "item"));
    }

    /** Count each root once; combos already include their own children. */
    public long total() {
        long sum = 0;
        for (CartComponent item : items) sum = Math.addExact(sum, item.price());
        return sum;
    }

    @Override public Iterator<CartLine> iterator() {
        return new CartIterator(List.copyOf(items).iterator());
    }
}
