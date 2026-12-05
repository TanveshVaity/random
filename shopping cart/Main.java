
import java.util.*;

public class Main {

    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("PASS  " + name);
            passed++;
        } else {
            System.out.println("FAIL  " + name);
            failed++;
        }
    }

    static void expectError(String name, Runnable code) {
        try {
            code.run();
            System.out.println("FAIL  " + name);
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("PASS  " + name);
            passed++;
        }
    }

    static boolean same(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    static Store newStore() {
        Store store = new Store();

        store.addProduct(new Product(1, "Laptop", 50000, 10));
        store.addProduct(new Product(2, "Mouse", 500, 20));
        store.addProduct(new Product(3, "Monitor", 5000, 10));

        return store;
    }

    public static void main(String[] args) {

        // 1. Unknown product
        Cart c1 = new Cart(newStore(), new NoDiscount());
        expectError("1 unknown product", () -> c1.addProduct(999, 1));

        // 2. Quantity more than stock
        Cart c2 = new Cart(newStore(), new NoDiscount());
        expectError("2 quantity more than stock", () -> c2.addProduct(1, 11));

        // 3. Remove product not in cart
        Cart c3 = new Cart(newStore(), new NoDiscount());
        expectError("3 remove product not in cart", () -> c3.removeProduct(1));

        // 4. Zero quantity
        Cart c4 = new Cart(newStore(), new NoDiscount());
        expectError("4 zero quantity", () -> c4.addProduct(1, 0));

        // 5. Same product added twice over stock
        Cart c5 = new Cart(newStore(), new NoDiscount());
        c5.addProduct(1, 6);
        expectError("5 same product twice over stock", () -> c5.addProduct(1, 6));

        // 6. Failed addition should not change cart
        Cart c6 = new Cart(newStore(), new NoDiscount());
        c6.addProduct(2, 2);

        expectError("6 invalid addition", () -> c6.addProduct(2, 100));
        check("Cart unchanged", same(c6.totalPrice(), 1000));

        // 7. No discount
        Cart c7 = new Cart(newStore(), new NoDiscount());
        c7.addProduct(2, 2);
        check("7 No discount = 1000", same(c7.totalPriceAfterDiscount(), 1000));

        // 8. 10% discount
        Cart c8 = new Cart(newStore(), new PercentOff());
        c8.addProduct(2, 2);
        check("8 Discount = 900", same(c8.totalPriceAfterDiscount(), 900));

        // 9. Maximum discount 200
        Cart c9 = new Cart(newStore(), new PercentOff());
        c9.addProduct(3, 1);
        check("9 Discount cap = 4800", same(c9.totalPriceAfterDiscount(), 4800));

        // 10. Remove product
        Cart c10 = new Cart(newStore(), new NoDiscount());
        c10.addProduct(2, 2);
        c10.removeProduct(2);
        check("10 Remove product = 0", same(c10.totalPrice(), 0));

        // 11. Read-only cart
        Cart c11 = new Cart(newStore(), new NoDiscount());
        c11.addProduct(2, 2);

        boolean readOnly = false;

        try {
            c11.getItems().put(1, 5);
        } catch (UnsupportedOperationException e) {
            readOnly = true;
        }

        check("11 Cart items are read-only", readOnly);

        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
