package cart;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.NoSuchElementException;

/** Standalone tests for Composite and Iterator. No external dependencies. */
public final class CartCoreTests {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    private static boolean rejects(Runnable operation, Class<? extends RuntimeException> type) {
        try { operation.run(); return false; }
        catch (RuntimeException ex) { return type.isInstance(ex); }
    }
    public static void main(String[] args) {
        Product book = new Product("Book", 300_000);
        Product pen = new Product("Pen", 50_000);
        Product headset = new Product("Headset", 400_000);
        Product mouse = new Product("Mouse", 200_000);
        Combo combo = new Combo("Student combo");
        combo.add(headset); combo.add(mouse);
        ShoppingCart cart = new ShoppingCart();
        check("Empty cart", cart.total() == 0 && !cart.iterator().hasNext());
        check("Leaf price and empty children", book.price() == 300_000 && !book.childIterator().hasNext());
        check("Combo subtotal", combo.price() == 600_000);
        cart.add(book); cart.add(pen); cart.add(combo);
        check("Root items counted once", cart.total() == 950_000);
        List<String> names = new ArrayList<>();
        List<Integer> depths = new ArrayList<>();
        for (CartLine line : cart) { names.add(line.item().name()); depths.add(line.depth()); }
        check("Preorder names", names.equals(List.of("Book", "Pen", "Student combo", "Headset", "Mouse")));
        check("Preorder depths", depths.equals(List.of(0, 0, 0, 1, 1)));
        Combo outer = new Combo("Outer"); outer.add(combo);
        check("Nested total and cycle rejection", outer.price() == 600_000 && rejects(() -> combo.add(outer), IllegalArgumentException.class));
        combo.remove(mouse);
        check("Remove updates combo and cart", combo.price() == 400_000 && cart.total() == 750_000);
        Iterator<CartLine> it = cart.iterator(); while (it.hasNext()) it.next();
        check("Exhausted next throws", rejects(it::next, NoSuchElementException.class));
        Iterator<CartComponent> children = combo.childIterator(); children.next();
        check("Iterator cannot mutate child storage", rejects(children::remove, UnsupportedOperationException.class));
        System.out.printf("CORE TEST RESULT: %d PASSED / 0 FAILED%n", passed);
    }
}
