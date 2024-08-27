import java.util.InputMismatchException;
import java.util.Scanner;

public class RateDeliveryService {
    private DeliveryService service;
    private Scanner scanner;

    public RateDeliveryService(DeliveryService service, Scanner scanner) {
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
        if (order != null && order.getStatus().equals("Completed")) {
            int rating = 0;
            boolean ratingflag = false;
            do {
                do {
                    try {
                        System.out.print("Enter Rating (1-10): ");
                        rating = this.scanner.nextInt();
                        this.scanner.nextLine();
                        ratingflag = false;
                    } catch (InputMismatchException ob) {
                        System.out.println("Invalid input. Try again.");
                        ratingflag = true;
                    }
                    if (rating < 1 || rating > 10) {
                        System.out.println("Invalid rating. Please enter a number between 1 and 10.");
                    }
                }while (ratingflag);
            } while (rating < 1 || rating > 10);
            order.setRating(rating);
            System.out.println("Thank you for your feedback!");
        } else {
            System.out.println("Order not found or not completed.");
        }
    }
}
