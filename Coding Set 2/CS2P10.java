import java.util.HashMap;

class Product {
    private int id;
    private String name;
    private double price;

    Product(int i, String n, double p) {
        id = i;
        name = n;
        price = p;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class CartItem {
    private Product product;
    private int quantity;

    CartItem(Product p, int q) {
        product = p;
        quantity = q;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int q) {
        quantity = q;
    }

    public double getAmount() {
        return product.getPrice() * quantity;
    }
}

class ShoppingCart {
    private HashMap<Integer, CartItem> cart = new HashMap<>();

    public void addProduct(Product p, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        if (cart.containsKey(p.getId())) {

            CartItem item = cart.get(p.getId());

            item.setQuantity(item.getQuantity() + quantity);

        } else {
            cart.put(p.getId(), new CartItem(p, quantity));
        }

        System.out.println("Product added to cart");
    }

    public void updateQuantity(int id, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity");
        } else if (cart.containsKey(id)) {

            cart.get(id).setQuantity(quantity);

            System.out.println("Quantity updated");

        } else {
            System.out.println("Product not found");
        }
    }

    public void removeProduct(int id) {

        if (cart.containsKey(id)) {
            cart.remove(id);
            System.out.println("Product removed");
        } else {
            System.out.println("Product not found");
        }
    }

    public double calculateTotal() {

        double total = 0;

        for (CartItem item : cart.values()) {
            total = total + item.getAmount();
        }

        return total;
    }

    public void displayCart() {

        System.out.println("\nProduct       Quantity      Amount");

        for (CartItem item : cart.values()) {

            System.out.printf("%-14s %-13d %.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getAmount());
        }

        double total = calculateTotal();
        double discount = 0;

        if (total >= 5000) {
            discount = total * 0.10;
        } else if (total >= 1000) {
            discount = total * 0.05;
        }

        System.out.printf("\nSubtotal: %.2f%n", total);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Final Amount: %.2f%n", total - discount);
    }
}

public class CS2P10 {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Keyboard", 800);
        Product p2 = new Product(102, "Mouse", 700);

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(p1, 2);
        cart.addProduct(p2, 1);

        cart.displayCart();
    }
}