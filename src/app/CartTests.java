package app;

import cart.*;
import checkout.*;
import checkout.decorator.*;
import checkout.strategy.*;

import java.util.ArrayList;
import java.util.List;

/** Self-contained test harness; does not require JUnit. Run CartTests.main. */
public final class CartTests {
    private static int pass;
    private static int fail;
    private CartTests() {}

    private static void expect(String label, long expected, long actual) {
        if (expected == actual) { pass++; System.out.println("PASS: " + label); }
        else { fail++; System.out.printf("FAIL: %s, expected %d, actual %d%n", label, expected, actual); }
    }

    private static void expectTrue(String label, boolean condition) {
        if (condition) { pass++; System.out.println("PASS: " + label); }
        else { fail++; System.out.println("FAIL: " + label); }
    }

    public static void main(String[] args) {
        Product book = new Product("Sach Design Patterns", 300_000);
        Product pen = new Product("But ky", 50_000);
        Combo combo = new Combo("Combo Sinh Vien");
        combo.add(new Product("Tai nghe", 400_000));
        combo.add(new Product("Chuot", 200_000));
        ShoppingCart cart = new ShoppingCart();
        cart.add(book); cart.add(pen); cart.add(combo);

        expect("Combo includes two products", 600_000, combo.price());
        expect("Cart totals root items once", 950_000, cart.total());

        List<String> lines = new ArrayList<>();
        List<Integer> depths = new ArrayList<>();
        for (CartLine l : cart) { lines.add(l.item().name()); depths.add(l.depth()); }
        expect("Depth-first iterator yields five lines", 5, lines.size());
        expectTrue("Nested item has depth 1", depths.equals(List.of(0, 0, 0, 1, 1)));
        expectTrue("Iterates product inside combo", lines.get(3).equals("Tai nghe"));

        OrderPrice wrapped = new ExpressDeliveryDecorator(new GiftWrapDecorator(new BaseOrder(cart)));
        expect("Decorator sum 20k + 30k", 1_000_000, wrapped.total());
        OrderPrice reversed = new GiftWrapDecorator(new ExpressDeliveryDecorator(new BaseOrder(cart)));
        expect("Decorator order does not affect total", wrapped.total(), reversed.total());

        CheckoutService checkout = new CheckoutService(wrapped, new PercentageDiscountStrategy(10));
        expect("10 percent discount", 900_000, checkout.finalAmount());
        checkout.setDiscountStrategy(new FixedAmountDiscountStrategy(150_000, 500_000));
        expect("Swap strategy at runtime", 850_000, checkout.finalAmount());
        checkout.setDiscountStrategy(new NoDiscountStrategy());
        expect("No discount", 1_000_000, checkout.finalAmount());

        Combo nested = new Combo("Combo Long Nhau");
        nested.add(combo); nested.add(new Product("USB", 100_000));
        expect("Nested combo computes total", 700_000, nested.price());
        boolean cycleRejected = false;
        try { combo.add(nested); } catch (IllegalArgumentException ex) { cycleRejected = true; }
        expectTrue("Reject indirect combo cycle", cycleRejected);

        OrderPrice extended = new ExtendedWarrantyDecorator(new BaseOrder(cart));
        expect("New warranty without cart change", 1_030_000, extended.total());
        expect("Breakage insurance decorator", 1_000_000, new InsuranceDecorator(new BaseOrder(cart)).total());
        checkout.setDiscountStrategy(new VipDiscountStrategy("GOLD", 15));
        expect("VIP strategy without cart change", 850_000, checkout.finalAmount());
        expect("Minimum threshold not met", 300_000,
                new FixedAmountDiscountStrategy(150_000, 500_000).afterDiscount(300_000));
        expect("Fixed discount never below zero", 0,
                new FixedAmountDiscountStrategy(200_000, 0).afterDiscount(100_000));

        System.out.printf("TEST RESULT: %d PASSED / %d FAILED%n", pass, fail);
        if (fail != 0) System.exit(1);
    }
}
