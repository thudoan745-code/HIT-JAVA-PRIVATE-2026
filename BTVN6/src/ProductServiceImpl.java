import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class ProductServiceImpl implements ProductService {
    private final List<Product> products = new ArrayList<>();

    public ProductServiceImpl() {
        products.add(new GeneralProduct("P01", "Tai nghe", 350_000));
        products.add(new Book("P02", "Lap trinh Java", 250_000));
        products.add(new Cake("P03", "Banh kem", 180_000));
    }

    public void validateProductData(String id, String name, double price) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Ten san pham khong duoc de trong.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Gia san pham phai lon hon 0.");
        }
    }

    @Override
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("San pham khong hop le.");
        }
        validateProductData(product.getId(), product.getName(), product.getPrice());
        if (products.contains(product)) {
            throw new IllegalArgumentException("San pham voi ID " + product.getId() + " da ton tai.");
        }
        products.add(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        throw new NoSuchElementException("Khong tim thay san pham voi ID: " + id);
    }
}