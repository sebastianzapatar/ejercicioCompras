import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Purchase {
    private Date date;
    private List<Product> products = new ArrayList<>();
    private double total;

    public Purchase() {
        this.date = new Date();
    }

    public Date getDate() { return date; }
    public List<Product> getProducts() { return products; }
    public double getTotal() { return total; }

    public void addProduct(Product product) {
        products.add(product);
        total += product.getPrice();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Date: ").append(date).append("\n");
        sb.append("Products:\n");
        for (Product p : products) {
            sb.append("  - ").append(p).append("\n");
        }
        sb.append("Total: $").append(total).append("\n");
        return sb.toString();
    }
}
