public class InventoryTest {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        // Add Products
        inventory.addProduct(
                new Product(101, "Laptop", 10, 50000));

        inventory.addProduct(
                new Product(102, "Mouse", 50, 500));

        inventory.addProduct(
                new Product(103, "Keyboard", 30, 1200));

        System.out.println("\n--- Inventory After Adding Products ---");
        inventory.displayProducts();

        // Update Product
        inventory.updateProduct(101, 15, 52000);

        System.out.println("\n--- Inventory After Update ---");
        inventory.displayProducts();

        // Delete Product
        inventory.deleteProduct(102);

        System.out.println("\n--- Inventory After Deletion ---");
        inventory.displayProducts();
    }
}

class Product {
    int id;
    String name;
    int quantity;
    int price;

    Product(int id, String name, int quantity, int price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}
