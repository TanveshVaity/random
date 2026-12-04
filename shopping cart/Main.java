
public class Main {

    public static void main(String[] args) {

        Store store = new Store();

        store.addProduct(new Product(1, "Laptop", 50000, 10));
        store.addProduct(new Product(2, "Mouse", 500, 20));
        store.addProduct(new Product(3, "Monitor", 5000, 10));

        Cart cart = new Cart(store, new NoDiscount());
        try {
            cart.addProduct(999, 1);
            System.out.println("Check 1: FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("Check 1: PASS");
        }

        try {
            cart.addProduct(1, 11);
            System.out.println("Check 2: FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("Check 2: PASS");
        }

        try {
            cart.removeProduct(1);
            System.out.println("Check 3: FAIL");
        } catch (IllegalArgumentException e) {
            System.out.println("Check 3: PASS");
        }

        Cart noDiscountCart = new Cart(store, new NoDiscount());
        noDiscountCart.addProduct(2, 2);
        if (noDiscountCart.totalPriceAfterDiscount() == 1000.0) {
            System.out.println("Check 4: PASS");
        } else {
            System.out.println("Check 4: FAIL");
        }

        Cart percentCart1 = new Cart(store, new PercentOff());
        percentCart1.addProduct(2, 2);
        if (percentCart1.totalPriceAfterDiscount() == 900.0) {
            System.out.println("Check 5: PASS");
        } else {
            System.out.println("Check 5: FAIL");
        }

        Cart percentCart2 = new Cart(store, new PercentOff());
        percentCart2.addProduct(3, 1);
        if (percentCart2.totalPriceAfterDiscount() == 4800.0) {
            System.out.println("Check 6: PASS");
        } else {
            System.out.println("Check 6: FAIL");
        }

        System.out.println("\n===== STORE PRODUCTS =====");
        store.printProducts();

        System.out.println("\n===== CART ITEMS =====");
        percentCart2.printCart();

        System.out.println("\n===== CHECKOUT =====");
        System.out.println("Subtotal: " + percentCart2.totalPrice());
        System.out.println("Final Total: " + percentCart2.totalPriceAfterDiscount());
    }
}
