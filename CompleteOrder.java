import java.util.InputMismatchException;
import java.util.Scanner;

public class CompleteOrder {
    private  DeliveryService service;
    private  Scanner scanner;

    public CompleteOrder(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void execute() {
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
        Order order = this.service.findOrderById(orderId);
        if (order != null) {
            this.service.completeOrder(orderId);
            System.out.println("Order marked as completed.");
        } else {
            System.out.println("Order not found.");
        }
    }
}