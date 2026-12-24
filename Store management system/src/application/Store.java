
package application;

import java.util.ArrayList;
import java.util.List;

import entities.*;
import entities.enums.OrderStatus;

public class Store {

    private List<Product> products = new ArrayList<>();
    private List<Client> clients = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    public void registerProduct(Product product) {
        products.add(product);
    }

    public void registerClient(Client client) {
        clients.add(client);
    }

    public void registerOrder(Order order) {
        orders.add(order);
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Client> getClients() {
        return clients;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public Product findProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public Client findClientById(int id) {
        for (Client client : clients) {
            if (client.getId() == id) {
                return client;
            }
        }
        return null;
    }

    public Order findOrderById(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    public boolean cancelOrder(int id) {
        Order order = findOrderById(id);

        if (order == null
                || order.getStatus() == OrderStatus.CANCELED
                || order.getStatus() == OrderStatus.DELIVERED) {
            return false;
        }

        for (OrderItem item : order.getItems()) {
            item.getProduct().addProduct(item.getQuantity());
        }

        order.setStatus(OrderStatus.CANCELED);
        return true;
    }

    public boolean updateOrderStatus(int id, OrderStatus status) {
        Order order = findOrderById(id);

        if (order == null || order.getStatus() == OrderStatus.CANCELED) {
            return false;
        }

        order.setStatus(status);
        return true;
    }

    public void showStatistics() {
        double stockValue = 0.0;
        double orderValue = 0.0;

        for (Product product : products) {
            stockValue += product.totalValueStock();
        }

        for (Order order : orders) {
            if (order.getStatus() != OrderStatus.CANCELED) {
                double subtotal = order.total();
                double discount = order.getClient().discount();

                orderValue += subtotal - (subtotal * discount);
            }
        }

        System.out.println("\n========== STORE STATISTICS ==========");
        System.out.println("Registered products: " + products.size());
        System.out.println("Registered clients: " + clients.size());
        System.out.println("Registered orders: " + orders.size());
        System.out.printf("Stock value: $%.2f%n", stockValue);
        System.out.printf("Order value: $%.2f%n", orderValue);
        System.out.println("======================================");
    }
}
