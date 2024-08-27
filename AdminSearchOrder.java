import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminSearchOrder {
    private DeliveryService service;
    private Scanner scanner;

    //Constructor που αρχικοποιει την υπηρεσια παραδοσης και το σκανερ
    public AdminSearchOrder(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    //Μεθοδος που κανει αναζητηση παραγγελιας συμφωνα με το id η το ονομα του πελλατη
    public void execute(){
        System.out.println("Search Order by:");
        System.out.println("1. Order ID");
        System.out.println("2. Customer Name");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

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
            System.out.println("Order Details:");
            System.out.println("Product 1: " + order.getProduct1().getName() + " - Quantity: " + order.getQuantity1());
            if (order.getProduct2() != null) {
                System.out.println("Product 2: " + order.getProduct2().getName() + " - Quantity: " + order.getQuantity2());
            }
            System.out.println("Status: " + order.getStatus());
            if (order.getLocker() != null) {
                System.out.println("Delivered to locker at address: " + order.getLocker().getAddress());
                System.out.println("Locker number: " + order.getLocker().getAvailableLocker());
            } else {
                System.out.println("Delivery address: " + order.getDeliveryAddress());
            }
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