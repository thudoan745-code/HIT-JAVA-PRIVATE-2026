public class Book extends Product {
    public Book(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public boolean isExpensive() {
        return getPrice() >= 200_000;
    }
}