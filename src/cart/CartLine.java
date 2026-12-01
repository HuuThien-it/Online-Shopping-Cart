package cart;

import java.util.Objects;

/** One line in a depth-first traversal; depth=0 is a top-level item. */
public record CartLine(CartComponent item, int depth) {
    public CartLine {
        Objects.requireNonNull(item, "item");
        if (depth < 0) throw new IllegalArgumentException("depth must be nonnegative");
    }
}
