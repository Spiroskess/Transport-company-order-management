import java.util.InputMismatchException;
import java.util.Scanner;

public class DriverMenu {
    private DeliveryService service;
    private Scanner scanner;

    public DriverMenu(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void showMenu() {
        CompleteOrder completeOrder = new CompleteOrder(this.service, this.scanner);

        while(true) {
            System.out.println("Driver Menu:");
            System.out.println("1. Complete Order");
            System.out.println("2. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = 0;
            try {
                choice = scanner.nextInt();
                this.scanner.nextLine();
            }catch (InputMismatchException ob){
                scanner.next();
            }
            switch (choice) {
                case 1:
                    completeOrder.execute();
                    break;
                case 2:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
