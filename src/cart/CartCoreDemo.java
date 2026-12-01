package cart;

/** Independent demo for the Composite + Iterator contribution. */
public final class CartCoreDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.add(new Product("Sach Design Patterns", 300_000));
        cart.add(new Product("But ky", 50_000));
        Combo combo = new Combo("Combo Sinh Vien");
        combo.add(new Product("Tai nghe", 400_000));
        combo.add(new Product("Chuot", 200_000));
        cart.add(combo);
        for (CartLine line : cart) {
            System.out.printf("%s%s: %d VND%n", "  ".repeat(line.depth()), line.item().name(), line.item().price());
        }
        System.out.println("TOTAL: " + cart.total() + " VND");
    }
}
