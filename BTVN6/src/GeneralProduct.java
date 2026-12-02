public class GeneralProduct extends Product {
    public GeneralProduct(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public boolean isExpensive() {
        return getPrice() >= 500_000;
    }
}