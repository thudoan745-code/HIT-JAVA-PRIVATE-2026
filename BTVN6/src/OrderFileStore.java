import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class OrderFileStore {
    private final Path filePath;

    public OrderFileStore(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public void saveOrders(List<Order> orders) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
            for (Order order : orders) {
                writer.write(order.toFileLine());
                writer.newLine();
            }
        }
    }

    public List<String> readOrderLines() throws IOException {
        if (!Files.exists(filePath)) {
            throw new FileNotFoundException("Khong tim thay file: " + filePath.toString());
        }
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }
}