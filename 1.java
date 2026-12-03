class FoodOrder {
    // Method 1: No arguments
    void placeOrder() {
        System.out.println("Food: Pizza");
        System.out.println("Quantity: 1");
        System.out.println("Price: Rs. 200");
        System.out.println("Total Amount: Rs. 200");
    }

    // Method 2: One argument
    void placeOrder(String foodName) {
        System.out.println("Food: " + foodName);
        System.out.println("Quantity: 1");
        System.out.println("Price: Not specified");
    }

    // Method 3: Two arguments
    void placeOrder(String foodName, int quantity) {
        System.out.println("Food: " + foodName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Not specified");
    }

    // Method 4: Three arguments
    void placeOrder(String foodName, int quantity, double price) {
        double total = quantity * price;
        System.out.println("Food: " + foodName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: Rs. " + price);
        System.out.println("Total Amount: Rs. " + total);
    }
}

public class FoodOrderDemo {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder();

        System.out.println("----- Default Order -----");
        order.placeOrder();

        System.out.println("\n----- Food Name Only -----");
        order.placeOrder("Burger");

        System.out.println("\n----- Food Name and Quantity -----");
        order.placeOrder("Pizza", 2);

        System.out.println("\n----- Complete Order Details -----");
        order.placeOrder("Biryani", 3, 180.0);
    }
}
