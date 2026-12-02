import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class OrderServiceImpl implements OrderService {
    private final List<Order> orders = new ArrayList<>();

    public OrderServiceImpl() {
        orders.add(new Order("O01", "C01", "P01", 2));
        orders.add(new Order("O02", "C02", "P02", 1));
    }

    public void validateOrderData(String orderId, String customerId, String productId, int quantity) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Ma don hang khong duoc de trong.");
        }
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Ma khach hang khong duoc de trong.");
        }
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0.");
        }
    }

    @Override
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Don hang khong hop le.");
        }
        validateOrderData(order.getOrderId(), order.getCustomerId(), order.getProductId(), order.getQuantity());
        for (Order existing : orders) {
            if (existing.getOrderId().equals(order.getOrderId())) {
                throw new IllegalArgumentException("Don hang voi ID " + order.getOrderId() + " da ton tai.");
            }
        }
        orders.add(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }

    @Override
    public Order findById(String id) {
        for (Order o : orders) {
            if (o.getOrderId().equals(id)) {
                return o;
            }
        }
        throw new NoSuchElementException("Khong tim thay don hang voi ID: " + id);
    }

    @Override
    public void updateOrder(String id, String newCustomerId, String newProductId, int newQuantity) {
        Order target = null;
        for (Order o : orders) {
            if (o.getOrderId().equals(id)) {
                target = o;
                break;
            }
        }
        if (target == null) {
            throw new NoSuchElementException("Khong tim thay don hang can sua voi ID: " + id);
        }
        validateOrderData(id, newCustomerId, newProductId, newQuantity);
        target.setCustomerId(newCustomerId);
        target.setProductId(newProductId);
        target.setQuantity(newQuantity);
    }

    @Override
    public void deleteOrder(String id) {
        Order target = null;
        for (Order o : orders) {
            if (o.getOrderId().equals(id)) {
                target = o;
                break;
            }
        }
        if (target == null) {
            throw new NoSuchElementException("Khong tim thay don hang can xoa voi ID: " + id);
        }
        orders.remove(target);
    }
}