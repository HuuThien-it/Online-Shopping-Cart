package cart;

import java.util.Collections;
import java.util.Iterator;

/** Component (Composite): common interface for a product or a combo. */
public interface CartComponent {
    String name();
    long price();

    /** Child traversal without exposing any internal List/Map representation. */
    default Iterator<CartComponent> childIterator() {
        return Collections.emptyIterator();
    }
}
