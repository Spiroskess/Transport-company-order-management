import java.util.InputMismatchException;
import java.util.Scanner;

public class ChangeAddress {
    private DeliveryService service;
    private Scanner scanner;

    public ChangeAddress(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void execute() {
        System.out.println("Search Order by:");
        System.out.println("1. Order ID");
        System.out.println("2. Customer Name");
        System.out.print("Enter your choice: ");
        int choice = 0;
        try {
            choice = this.scanner.nextInt();
            this.scanner.nextLine();
        }catch (InputMismatchException ob){
            scanner.next();
        }
        Order order = null;

        switch (choice) {
            case 1:
                int orderId = 0;
                boolean orderIdflag;
                do {
                    try {
                        System.out.print("Enter Order ID: ");
                        orderId = scanner.nextInt();
                        scanner.nextLine();
                        orderIdflag = false;

                    } catch (InputMismatchException ob) {
                        scanner.next();
                        System.out.println("Invalid input. Try again.");
                        orderIdflag = true;
                    }
                }while (orderIdflag);
                order = service.findOrderById(orderId);
                break;
            case 2:
                System.out.print("Enter Customer First Name: ");
                String firstName = scanner.nextLine();
                System.out.print("Enter Customer Last Name: ");
                String lastName = scanner.nextLine();
                order = findOrderByCustomerName(firstName, lastName);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                return;
        }

        if (order != null) {
            if (order.getLocker() != null) {
                System.out.println("Cannot change address for orders delivered to lockers.");
                return;
            }
            System.out.print("Enter new delivery address: ");
            String newAddress = scanner.nextLine();
            service.changeOrderAddress(order.getId(), newAddress);
            System.out.println("Address updated successfully.");
        } else {
            System.out.println("Order not found.");
        }
    }

    private Order findOrderByCustomerName(String firstName, String lastName) {
        for (Order order : service.getOrders()) {
            if (order.getCustomer().getFirstName().equalsIgnoreCase(firstName) &&
                    order.getCustomer().getLastName().equalsIgnoreCase(lastName)) {
                return order;
            }
        }
        return null;
    }

}