import lombok.Getter;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    @Getter
    private List<Product> products;

    public Cart() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void clear() {
        products.clear();
    }

    public void removeProductById(int productId) {
        products.removeIf(p -> p.getId() == productId);
    }

    public double getTotalPrice() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public String toString() {
        if (products.isEmpty()) return "Кошик порожній.";
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product product : products) {
            sb.append(product.toString()).append("\n");
        }
        sb.append("Загальна вартість: ").append(getTotalPrice());
        return sb.toString();
    }
}
