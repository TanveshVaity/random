import java.util.HashMap;
import java.util.Map;

public class Store {
    private Map<Integer, Product> products;

    public Store(){
        this.products = new HashMap<>();
    }

    public void addProduct(Product product){
        products.put(product.getPrivateId(), product);
    }

    public Product getProduct(int productId) {
        return products.get(productId);
    }

    public void printProducts() {
        for (Product product : products.values()) {
            System.out.println(
                "ID: " + product.getPrivateId() +
                ", Name: " + product.getName() +
                ", Price: " + product.getPrice() +
                ", Stock: " + product.getStock()
            );
        }
    }
}
