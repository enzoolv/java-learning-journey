package application;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import entities.*;
import entities.enums.OrderStatus;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Store store = new Store();

        int productId = 1;
        int clientId = 1;
        int orderId = 1;

        System.out.print("Do you want to start? (y/n): ");
        String option = sc.nextLine();

        if (option.equalsIgnoreCase("y")) {

            boolean running = true;

            while (running) {

                showMenu();

                System.out.print("Choose an option: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a number!");
                    sc.nextLine();
                    continue;
                }

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        if (registerProduct(sc, store, productId)) {
                            productId++;
                        }
                        break;

                    case 2:
                        listProducts(store);
                        break;

                    case 3:
                        if (registerClient(sc, store, clientId)) {
                            clientId++;
                        }
                        break;

                    case 4:
                        listClients(store);
                        break;

                    case 5:
                        orderId = createOrder(sc, store, orderId);
                        break;

                    case 6:
                        listOrders(store);
                        break;

                    case 7:
                        searchProduct(sc, store);
                        break;

                    case 8:
                        updateOrderStatus(sc, store);
                        break;

                    case 9:
                        cancelOrder(sc, store);
                        break;

                    case 10:
                        store.showStatistics();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Closing the system...");
                        break;

                    default:
                        System.out.println("Invalid option!");
                        break;
                }
            }

        } else if (option.equalsIgnoreCase("n")) {

            System.out.println("Closing the system...");

        } else {

            System.out.println("Invalid option!");
        }

        sc.close();
    }

    public static void showMenu() {

        System.out.println("\n========== STORE MANAGEMENT ==========");
        System.out.println("1 - Register product");
        System.out.println("2 - List products");
        System.out.println("3 - Register client");
        System.out.println("4 - List clients");
        System.out.println("5 - Create order");
        System.out.println("6 - List orders");
        System.out.println("7 - Search product by ID");
        System.out.println("8 - Update order status");
        System.out.println("9 - Cancel order");
        System.out.println("10 - Show store statistics");
        System.out.println("0 - Exit");
        System.out.println("======================================");
    }

    public static boolean registerProduct(
            Scanner sc, Store store, int id) {

        System.out.print("Product name: ");
        String name = sc.nextLine();

        System.out.print("Product price: ");

        if (!sc.hasNextDouble()) {
            System.out.println("Invalid price!");
            sc.nextLine();
            return false;
        }

        double price = sc.nextDouble();

        System.out.print("Product quantity: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid quantity!");
            sc.nextLine();
            return false;
        }

        int quantity = sc.nextInt();
        sc.nextLine();

        if (name.isBlank() || price <= 0 || quantity < 0) {
            System.out.println("Invalid product data!");
            return false;
        }

        Product product = new Product(id, name, price, quantity);

        store.registerProduct(product);

        System.out.println("Product registered!");

        return true;
    }

    public static void listProducts(Store store) {

        if (store.getProducts().isEmpty()) {
            System.out.println("No products registered.");
            return;
        }

        for (Product product : store.getProducts()) {
            System.out.println(product);
        }
    }

    public static void searchProduct(Scanner sc, Store store) {

        System.out.print("Enter product ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID!");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();
        sc.nextLine();

        Product product = store.findProductById(id);

        if (product == null) {
            System.out.println("Product not found!");
        } else {
            System.out.println(product);
        }
    }

    public static boolean registerClient(
            Scanner sc, Store store, int id) {

        System.out.println("1 - Individual client");
        System.out.println("2 - Company client");

        System.out.print("Choose client type: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid client type!");
            sc.nextLine();
            return false;
        }

        int type = sc.nextInt();
        sc.nextLine();

        if (type != 1 && type != 2) {
            System.out.println("Invalid client type!");
            return false;
        }

        System.out.print("Client name: ");
        String name = sc.nextLine();

        System.out.print("Client email: ");
        String email = sc.nextLine();

        if (name.isBlank() || email.isBlank()) {
            System.out.println("Name and email cannot be empty!");
            return false;
        }

        if (type == 1) {

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Birth date (YYYY-MM-DD): ");
            LocalDate birthDate;

            try {
                birthDate = LocalDate.parse(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid date!");
                return false;
            }

            Client client = new IndividualClient(
                id, name, email, cpf, birthDate
            );

            store.registerClient(client);

        } else {

            System.out.print("CNPJ: ");
            String cnpj = sc.nextLine();

            System.out.print("Number of employees: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid number!");
                sc.nextLine();
                return false;
            }

            int employeesNumber = sc.nextInt();
            sc.nextLine();

            if (employeesNumber < 0) {
                System.out.println("Invalid number of employees!");
                return false;
            }

            Client client = new CompanyClient(
                id, name, email, cnpj, employeesNumber
            );

            store.registerClient(client);
        }

        System.out.println("Client registered!");

        return true;
    }

    public static void listClients(Store store) {

        if (store.getClients().isEmpty()) {
            System.out.println("No clients registered.");
            return;
        }

        for (Client client : store.getClients()) {
            System.out.println(client);
        }
    }

    public static int createOrder(
            Scanner sc, Store store, int id) {

        System.out.print("Enter client ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID!");
            sc.nextLine();
            return id;
        }

        int clientId = sc.nextInt();
        sc.nextLine();

        Client client = store.findClientById(clientId);

        if (client == null) {
            System.out.println("Client not found!");
            return id;
        }

        Order order = new Order(
            id,
            client,
            OrderStatus.PENDING
        );

        while (true) {

            System.out.print("Enter product ID (0 to finish): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid ID!");
                sc.nextLine();
                continue;
            }

            int productId = sc.nextInt();
            sc.nextLine();

            if (productId == 0) {
                break;
            }

            Product product = store.findProductById(productId);

            if (product == null) {
                System.out.println("Product not found!");
                continue;
            }

            System.out.print("Quantity: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid quantity!");
                sc.nextLine();
                continue;
            }

            int quantity = sc.nextInt();
            sc.nextLine();

            if (quantity <= 0 || quantity > product.getQuantity()) {
                System.out.println(
                    "Invalid quantity or insufficient stock!"
                );
                continue;
            }

            OrderItem item = new OrderItem(
                product,
                quantity,
                product.getPrice()
            );

            order.addItem(item);
            product.removeProduct(quantity);

            System.out.println("Item added!");
        }

        if (order.getItems().isEmpty()) {
            System.out.println("Order not created: no items added.");
            return id;
        }

        store.registerOrder(order);

        double subtotal = order.total();
        double discount = client.discount();
        double finalTotal = subtotal - (subtotal * discount);

        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Discount: %.0f%%%n", discount * 100);
        System.out.printf("Final total: $%.2f%n", finalTotal);

        System.out.println("Order created!");

        return id + 1;
    }

    public static void listOrders(Store store) {

        if (store.getOrders().isEmpty()) {
            System.out.println("No orders registered.");
            return;
        }

        for (Order order : store.getOrders()) {
            System.out.println(order);
        }
    }

    public static void updateOrderStatus(
            Scanner sc, Store store) {

        System.out.print("Enter order ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID!");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();
        sc.nextLine();

        Order order = store.findOrderById(id);

        if (order == null) {
            System.out.println("Order not found!");
            return;
        }

        System.out.println("1 - PENDING");
        System.out.println("2 - PROCESSING");
        System.out.println("3 - SHIPPED");
        System.out.println("4 - DELIVERED");

        System.out.print("Choose new status: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid status!");
            sc.nextLine();
            return;
        }

        int option = sc.nextInt();
        sc.nextLine();

        if (option < 1 || option > 4) {
            System.out.println("Invalid status!");
            return;
        }

        OrderStatus status = OrderStatus.values()[option - 1];

        if (store.updateOrderStatus(id, status)) {
            System.out.println("Status updated!");
        } else {
            System.out.println("Unable to update status!");
        }
    }

    public static void cancelOrder(
            Scanner sc, Store store) {

        System.out.print("Enter order ID: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid ID!");
            sc.nextLine();
            return;
        }

        int id = sc.nextInt();
        sc.nextLine();

        if (store.cancelOrder(id)) {
            System.out.println("Order canceled!");
            System.out.println("Stock restored!");
        } else {
            System.out.println("Unable to cancel order!");
        }
    }
}