import java.util.Collection;
import java.util.Collections;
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

    public void addProduct(int privateId, int qty){
        Product product = store.getProduct(privateId);
        if(product == null){
            throw new IllegalArgumentException("Product does not exist");
        }
        if(qty > product.getStock()){
            throw new IllegalArgumentException("You can not add product more than qty");
        }
        if(qty <= 0){
            throw new IllegalArgumentException("You can add only one or more than one qty in cart");
        }
        int existingQty = cart.getOrDefault(privateId, 0);
        if (existingQty + qty > product.getStock()) {
            throw new IllegalArgumentException("Cannot add product more than the stock");
        }

        cart.put(privateId, cart.getOrDefault(privateId, 0) + qty);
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
        double price = totalPrice();
        return discountPolicy.apply(price);
    }

    public Map<Integer, Integer> getItems() {
        return Collections.unmodifiableMap(cart);
    }
}
