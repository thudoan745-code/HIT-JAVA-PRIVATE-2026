public class Order {
    private String orderId;
    private String customerId;
    private String productId;
    private int quantity;

    public Order(String orderId, String customerId, String productId, int quantity) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String toFileLine() {
        return orderId + "|" + customerId + "|" + productId + "|" + quantity;
    }

    @Override
    public String toString() {
        return String.format("Order[%s] Customer=%s, Product=%s, Qty=%d",
                orderId, customerId, productId, quantity);
    }
}