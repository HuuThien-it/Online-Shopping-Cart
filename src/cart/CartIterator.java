package cart;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/** ConcreteIterator: pre-order traversal of products and nested combos. */
public final class CartIterator implements Iterator<CartLine> {
    private record Frame(Iterator<CartComponent> items, int depth) {}
    private final Deque<Frame> pending = new ArrayDeque<>();

    public CartIterator(Iterator<CartComponent> rootItems) {
        pending.push(new Frame(rootItems, 0));
    }

    @Override public boolean hasNext() {
        while (!pending.isEmpty() && !pending.peek().items().hasNext()) pending.pop();
        return !pending.isEmpty();
    }

    @Override public CartLine next() {
        if (!hasNext()) throw new NoSuchElementException();
        Frame parent = pending.peek();
        CartComponent item = parent.items().next();
        Iterator<CartComponent> childItems = item.childIterator();
        if (childItems.hasNext()) pending.push(new Frame(childItems, parent.depth() + 1));
        return new CartLine(item, parent.depth());
    }
}
