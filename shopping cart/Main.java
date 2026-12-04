
public class Main {
    public static void main(String[] args) {

        Store store = new Store();
        store.addProduct(new Product(1, "Laptop", 50000, 10));
        store.addProduct(new Product(2, "Mouse", 500, 20));
        store.addProduct(new Product(3, "Keyboard", 2000, 5));

        System.out.println("===== STORE PRODUCTS =====");
        store.printProducts();

        DiscountPolicy percentOff = new PercentOff();

        Cart cart = new Cart(store, percentOff);

        cart.addProduct(1, 2);
        cart.addProduct(2, 3);
        cart.addProduct(3, 1);

        System.out.println("\n===== CART ITEMS =====");
        cart.printCart();

        System.out.println("\nSubtotal: " +  cart.totalPrice());
        System.out.println("Total after discount: " + cart.totalPriceAfterDiscount());

        cart.removeProduct(2);
        System.out.println("\n===== CART AFTER REMOVAL =====");
        cart.printCart();

        System.out.println("Updated total: " + cart.totalPrice());
        System.out.println("Updated Total after discount: " + cart.totalPriceAfterDiscount());

        DiscountPolicy noDiscount = new NoDiscount();
        Cart secondCart = new Cart(store, noDiscount);
        secondCart.addProduct(1, 1);

        System.out.println("\n===== NO DISCOUNT =====");
        System.out.println("Total: " + secondCart.totalPrice());
        System.out.println("Total after discount: " + secondCart.totalPriceAfterDiscount());
    }
}
