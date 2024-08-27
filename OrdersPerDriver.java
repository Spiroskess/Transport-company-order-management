import java.util.List;
import java.util.Scanner;

public class OrdersPerDriver {
    private DeliveryService service;
    private Scanner scanner;

    public OrdersPerDriver(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void execute() {
        System.out.print("Enter driver first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter driver last name: ");
        String lastName = scanner.nextLine();

        // Αναζητα τον οδηγο με βαση το ονομα και το επωνυμο
        Driver driver = service.findDriverByName(firstName, lastName);
        if (driver == null) {
            System.out.println("Driver not found.");
            return;
        }

        List<Order> orders = service.generateOrdersByDriver(driver);
        if (orders.isEmpty()) {
            System.out.println("No orders found for this driver.");
            return;
        }

        int lockerOrdersPending = 0;
        int lockerOrdersCompleted = 0;
        int homeOrdersPending = 0;
        int homeOrdersCompleted = 0;

        for (Order order : orders) {
            if (order.getLocker() != null) {
                if (order.getStatus().equals("Completed")) {
                    lockerOrdersCompleted++;
                } else {
                    lockerOrdersPending++;
                }
            } else {
                if (order.getStatus().equals("Completed")) {
                    homeOrdersCompleted++;
                } else {
                    homeOrdersPending++;
                }
            }
        }

        System.out.println("Order Report for Driver: " + driver.getFirstName() + " " + driver.getLastName());
        System.out.println("Locker Orders Pending: " + lockerOrdersPending);
        System.out.println("Locker Orders Completed: " + lockerOrdersCompleted);
        System.out.println("Home Orders Pending: " + homeOrdersPending);
        System.out.println("Home Orders Completed: " + homeOrdersCompleted);
    }
}
