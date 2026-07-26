import java.util.Arrays;
import java.util.Random;

public class prt {
    private double[] productPrices;
    private int size;

    public prt(int capacity) {
        productPrices = new double[capacity];
        size = 0;
    }

    // Simulate adding products to the cart
    public void addProduct(double price) {
        if (size < productPrices.length) {
            productPrices[size] = price;
            size++;
        } else {
            System.out.println("Cart is full. Cannot add more products.");
        }
    }

    // Simulate removing a product by shifting the remaining elements left
    public void removeProduct(int index) {
        if (index >= 0 && index < size) {
            for (int i = index; i < size - 1; i++) {
                productPrices[i] = productPrices[i + 1];
            }
            productPrices[size - 1] = 0; // Optional: Reset the last element to 0
            size--;
        } else {
            System.out.println("Invalid index. Cannot remove product.");
        }
    }

    // Calculate and print the total price of items in the cart
    public double calculateTotalPrice() {
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += productPrices[i];
        }
        return total;
    }

    // Find the most expensive and least expensive item in the cart
    public void findMostAndLeastExpensive() {
        if (size == 0) {
            System.out.println("Cart is empty.");
            return;
        }

        double mostExpensive = productPrices[0];
        double leastExpensive = productPrices[0];

        for (int i = 1; i < size; i++) {
            if (productPrices[i] > mostExpensive) {
                mostExpensive = productPrices[i];
            }
            if (productPrices[i] < leastExpensive) {
                leastExpensive = productPrices[i];
            }
        }

        System.out.println("Most Expensive Item: " + mostExpensive);
        System.out.println("Least Expensive Item: " + leastExpensive);
    }

    public static void main(String[] args) {
        prt cart = new prt(10);
        Random rand = new Random();

        // Simulate adding products to the cart
        for (int i = 0; i < 10; i++) {
            cart.addProduct(rand.nextDouble() * 100);
        }

        // Print the product prices
        System.out.println("Product Prices: " + Arrays.toString(cart.productPrices));

        // Calculate and print the total price
        double totalPrice = cart.calculateTotalPrice();
        System.out.println("Total Price: " + totalPrice);

        // Find and print the most and least expensive items
        cart.findMostAndLeastExpensive();

        // Simulate removing a product
        cart.removeProduct(2);
        System.out.println("Product Prices after removal: " + Arrays.toString(cart.productPrices));

        // Recalculate and print the total price
        totalPrice = cart.calculateTotalPrice();
        System.out.println("Total Price after removal: " + totalPrice);
    }
}
