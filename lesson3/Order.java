package lesson3;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private List<Product> products;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {

        double total = 0;

        for (Product p : products) {
            total += p.getPrice();
        }

        return total;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("Order ID: ")
                .append(orderId)
                .append("\n");

        for (Product p : products) {
            sb.append(p).append("\n");
        }

        sb.append("Total: ")
                .append(calculateTotal());

        return sb.toString();
    }
}