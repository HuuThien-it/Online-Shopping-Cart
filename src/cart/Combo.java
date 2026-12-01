package cart;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.Collections;

/** Composite: a combo may contain products or other combos. */
public final class Combo implements CartComponent {
    private final String comboName;
    private final List<CartComponent> children = new ArrayList<>();

    public Combo(String name) {
        this.comboName = Objects.requireNonNull(name, "name");
        if (name.isBlank()) throw new IllegalArgumentException("Combo name is blank");
    }

    public void add(CartComponent item) {
        Objects.requireNonNull(item, "item");
        if (containsReference(item, this))
            throw new IllegalArgumentException("A combo cannot contain itself, directly or indirectly");
        children.add(item);
    }

    public void remove(CartComponent item) { children.remove(Objects.requireNonNull(item, "item")); }

    private static boolean containsReference(CartComponent root, CartComponent target) {
        Set<CartComponent> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<CartComponent> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            CartComponent current = stack.pop();
            if (current == target) return true;
            if (!seen.add(current)) continue;
            Iterator<CartComponent> it = current.childIterator();
            while (it.hasNext()) stack.push(it.next());
        }
        return false;
    }

    @Override public String name() { return comboName; }

    @Override public long price() {
        long sum = 0;
        for (CartComponent item : children) sum = Math.addExact(sum, item.price());
        return sum;
    }

    @Override public Iterator<CartComponent> childIterator() {
        return List.copyOf(children).iterator();
    }
}
