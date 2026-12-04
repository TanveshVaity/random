public class Product {
    int privateId;
    String name;
    double price;
    int stock;

    public Product(int privateId, String name, double price, int stock){
        this.privateId = privateId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getPrivateId(){
        return privateId;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public int getStock(){
        return stock;
    }
}
