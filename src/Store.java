import java.util.ArrayList;
import java.util.List;

public class Store {
    private String name;
    private Address address;
    private List<Product> products = new ArrayList<>();

    public Store(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public Address getAddress() { return address; }
    public List<Product> getProducts() { return products; }

    public void addProduct(Product product) {
        products.add(product);
    }

    @Override
    public String toString() {
        return name + " - " + address;
    }
}
