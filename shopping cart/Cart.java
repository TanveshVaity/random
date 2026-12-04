import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Integer, Integer> cart;
    private Store store;
    private DiscountPolicy discountPolicy;

    public Cart(Store store, DiscountPolicy discountPolicy){
        this.cart = new HashMap<>();
        this.store = store;
        this.discountPolicy = discountPolicy;
    }

    public void addProduct(int privateId, int stock){
        Product product = store.getProduct(privateId);
        if(product == null){
            throw new IllegalArgumentException("Product does not exist");
        }
        if(stock > product.getStock()){
            throw new IllegalArgumentException("You can not add product more than stock");
        }
        if(stock <= 0){
            throw new IllegalArgumentException("You can add only one or more than one stock in cart");
        }

        cart.put(privateId, stock);
    }

    public void removeProduct(int privateId){
        if(!cart.containsKey(privateId)){
            throw new IllegalArgumentException("Product is not added in the cart");
        }
        cart.remove(privateId);
    }

    public void printCart() {
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product product = store.getProduct(entry.getKey());

            System.out.println(
                "ID: " + product.getPrivateId() +
                ", Name: " + product.getName() +
                ", Price: " + product.getPrice() +
                ", Quantity: " + entry.getValue() +
                ", Total: " + (product.getPrice() * entry.getValue())
            );
        }
    }

    public double totalPrice(){
        double price = 0;
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product product = store.getProduct(entry.getKey());
            price += (product.getPrice() * entry.getValue());
        }
        return price;
    }

    public double totalPriceAfterDiscount(){
        double price = 0;
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product product = store.getProduct(entry.getKey());
            price += (product.getPrice() * entry.getValue());
        }
        return discountPolicy.apply(price);
    }
}
