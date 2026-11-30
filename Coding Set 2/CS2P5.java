import java.util.HashMap;
import java.util.Map;

class Product {
    private int productId;
    private String name;
    private double price;
    private int quantity;

    public Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "ID: " + productId + " | Name: " + name + " | Price: " + price + " | Quantity: " + quantity;
    }
}

public class CS2P5 {
    private HashMap<Integer, Product> catalogue = new HashMap<>();

    public void addProduct(Product product) {
        if (catalogue.containsKey(product.getProductId())) {
            System.out.println("Product with ID " + product.getProductId() + " already exists.");
        } else {
            catalogue.put(product.getProductId(), product);
            System.out.println("Added: " + product.getName());
        }
    }

    public Product searchProduct(int productId) {
        return catalogue.get(productId);
    }

    public void updatePrice(int productId, double newPrice) {
        Product product = catalogue.get(productId);
        if (product != null) {
            product.setPrice(newPrice);
            System.out.println("Updated price for ID " + productId + " to " + newPrice);
        } else {
            System.out.println("Product with ID " + productId + " not found.");
        }
    }

    public void removeProduct(int productId) {
        if (catalogue.remove(productId) != null) {
            System.out.println("Removed product with ID " + productId);
        } else {
            System.out.println("Product with ID " + productId + " not found.");
        }
    }

    public void displayAllProducts() {
        if (catalogue.isEmpty()) {
            System.out.println("Catalogue is empty.");
            return;
        }
        for (Map.Entry<Integer, Product> entry : catalogue.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    public static void main(String[] args) {
        CS2P5 store = new CS2P5();

        store.addProduct(new Product(101, "Laptop", 55000.0, 10));
        store.addProduct(new Product(102, "Mouse", 750.0, 50));
        store.addProduct(new Product(103, "Keyboard", 1500.0, 30));
        store.addProduct(new Product(104, "Gaming Laptop", 85000.0, 5));

        System.out.println("\nAll Products:");
        store.displayAllProducts();

        System.out.println("\nSearching for ID 102:");
        Product found = store.searchProduct(102);
        System.out.println(found != null ? found : "Product not found.");

        System.out.println();
        store.updatePrice(102, 850.0);
        store.removeProduct(103);

        System.out.println("\nUpdated Catalogue:");
        store.displayAllProducts();
    }
}