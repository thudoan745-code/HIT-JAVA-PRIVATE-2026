import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class HitShop {
    private static final String ORDERS_FILE = "orders.txt";

    private final Scanner scanner = new Scanner(System.in);
    private final ProductService productService = new ProductServiceImpl();
    private final OrderService orderService = new OrderServiceImpl();
    private final OrderFileStore orderFileStore = new OrderFileStore(ORDERS_FILE);

    public static void main(String[] args) {
        new HitShop().run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String rawChoice = scanner.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(rawChoice);
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số nguyên.");
                continue;
            }

            switch (choice) {
                case 1:
                    handleAddOrder();
                    break;
                case 2:
                    handleViewOrders();
                    break;
                case 3:
                    handleUpdateOrder();
                    break;
                case 4:
                    handleDeleteOrder();
                    break;
                case 5:
                    handleCheckExpensiveProduct();
                    break;
                case 6:
                    handlePayment();
                    break;
                case 7:
                    handleSaveOrdersToFile();
                    break;
                case 8:
                    handleReadOrdersFromFile();
                    break;
                case 0:
                    running = false;
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
                    break;
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== HITSHOP MENU =====");
        System.out.println("1. Them don hang");
        System.out.println("2. Xem danh sach don hang");
        System.out.println("3. Sua don hang");
        System.out.println("4. Xoa don hang");
        System.out.println("5. Kiem tra san pham co dat hay khong");
        System.out.println("6. Thanh toan don hang");
        System.out.println("7. Lưu danh sách đơn hàng ra file");
        System.out.println("8. Đọc danh sách đơn hàng từ file");
        System.out.println("0. Thoat");
        System.out.print("Nhap lua chon: ");
    }

    private void handleAddOrder() {
        try {
            System.out.print("Nhap ma don hang: ");
            String orderId = scanner.nextLine().trim();
            System.out.print("Nhap ma khach hang: ");
            String customerId = scanner.nextLine().trim();
            System.out.print("Nhap ma san pham: ");
            String productId = scanner.nextLine().trim();
            System.out.print("Nhap so luong: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            Order order = new Order(orderId, customerId, productId, quantity);
            orderService.addOrder(order);
            System.out.println("Them don hang thanh cong.");
        } catch (NumberFormatException e) {
            System.out.println("So luong phai la so nguyen.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleViewOrders() {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("Danh sach don hang trong.");
            return;
        }
        for (Order order : orders) {
            System.out.println(order);
        }
    }

    private void handleUpdateOrder() {
        System.out.print("Nhap ma don hang can sua: ");
        String id = scanner.nextLine().trim();
        try {
            System.out.print("Nhap ma khach hang moi: ");
            String customerId = scanner.nextLine().trim();
            System.out.print("Nhap ma san pham moi: ");
            String productId = scanner.nextLine().trim();
            System.out.print("Nhap so luong moi: ");
            int quantity = Integer.parseInt(scanner.nextLine().trim());

            orderService.updateOrder(id, customerId, productId, quantity);
            System.out.println("Cap nhat don hang thanh cong.");
        } catch (NumberFormatException e) {
            System.out.println("So luong phai la so nguyen.");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleDeleteOrder() {
        System.out.print("Nhap ma don hang can xoa: ");
        String id = scanner.nextLine().trim();
        try {
            orderService.deleteOrder(id);
            System.out.println("Xoa don hang thanh cong.");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleCheckExpensiveProduct() {
        System.out.print("Nhap ma san pham can kiem tra: ");
        String id = scanner.nextLine().trim();
        try {
            Product product = productService.findById(id);
            if (product.isExpensive()) {
                System.out.println("San pham " + product.getName() + " la san pham dat.");
            } else {
                System.out.println("San pham " + product.getName() + " khong phai san pham dat.");
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handlePayment() {
        System.out.print("Nhap ma don hang can thanh toan: ");
        String orderId = scanner.nextLine().trim();
        try {
            Order order = orderService.findById(orderId);
            Product product = productService.findById(order.getProductId());
            double total = product.getPrice() * order.getQuantity();

            System.out.println("Chon phuong thuc thanh toan (1: MoMo, 2: Bank): ");
            String method = scanner.nextLine().trim();
            PaymentService paymentService = "2".equals(method)
                    ? new BankPaymentService()
                    : new MoMoPaymentService();
            paymentService.pay(total);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleSaveOrdersToFile() {
        try {
            orderFileStore.saveOrders(orderService.getAllOrders());
            System.out.println("Lưu danh sách đơn hàng thành công.");
        } catch (IOException e) {
            System.out.println("Không thể ghi file.");
        }
    }

    private void handleReadOrdersFromFile() {
        try {
            List<String> lines = orderFileStore.readOrderLines();
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Không tìm thấy file " + ORDERS_FILE + ".");
        } catch (IOException e) {
            System.out.println("Không thể đọc file.");
        }
    }
}