public class Cake extends Product {
    public Cake(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public boolean isExpensive() {
        return getPrice() >= 150_000;
    }
}