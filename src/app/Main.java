package app;

import cart.*;
import checkout.*;
import checkout.decorator.*;
import checkout.strategy.*;

/** Demo: Composite + Iterator + Decorator + Strategy (JDK 17+). */
public final class Main {
    private Main() {}

    public static void main(String[] args) {
        Product book = new Product("Sach Design Patterns", 300_000);
        Product pen = new Product("But ky", 50_000);
        Product headset = new Product("Tai nghe", 400_000);
        Product mouse = new Product("Chuot", 200_000);

        Combo studentCombo = new Combo("Combo Sinh Vien");
        studentCombo.add(headset);
        studentCombo.add(mouse);

        ShoppingCart cart = new ShoppingCart();
        cart.add(book);
        cart.add(pen);
        cart.add(studentCombo);

        System.out.println("===== 1. COMPOSITE + ITERATOR =====");
        for (CartLine line : cart) {
            String indent = "  ".repeat(line.depth());
            System.out.printf("%s- %s: %s%n", indent, line.item().name(), Money.format(line.item().price()));
        }
        System.out.println("TONG GOC (khong cong trung con cua combo): " + Money.format(cart.total()));

        OrderPrice order = new BaseOrder(cart);
        order = new GiftWrapDecorator(order);
        order = new ExpressDeliveryDecorator(order);
        System.out.println("\n===== 2. DECORATOR =====");
        System.out.println("Dich vu: " + order.description());
        System.out.println("TONG SAU DICH VU: " + Money.format(order.total()));

        CheckoutService checkout = new CheckoutService(order, new PercentageDiscountStrategy(10));
        System.out.println("\n===== 3. STRATEGY (RUNTIME) =====");
        System.out.println(checkout.discountDescription() + ": " + Money.format(checkout.finalAmount()));

        checkout.setDiscountStrategy(new FixedAmountDiscountStrategy(150_000, 500_000));
        System.out.println(checkout.discountDescription() + ": " + Money.format(checkout.finalAmount()));
    }
}
