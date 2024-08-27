import java.util.InputMismatchException;
import java.util.Scanner;

public class ChangeDriver {
    private DeliveryService service;
    private Scanner scanner;

    public ChangeDriver(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void execute() {
        int orderId = 0;
        boolean orderIdflag = false;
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

        Order order = service.findOrderById(orderId);
        if (order != null) {
            System.out.print("Enter new driver first name: ");
            String driverFirstName = scanner.nextLine();
            System.out.print("Enter new driver last name: ");
            String driverLastName = scanner.nextLine();

            Driver newDriver = service.findDriverByName(driverFirstName, driverLastName);
            if (newDriver != null) {
                System.out.println("Driver changed successfully.");
            } else {
                System.out.println("Driver not found.");
            }
        } else {
            System.out.println("Order not found.");
        }
    }
}
