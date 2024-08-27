import java.util.InputMismatchException;
import java.util.Scanner;

public class CustomerMenu {
    private  DeliveryService service;
    private  Scanner scanner;

    public CustomerMenu(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void showMenu() throws InputMismatchException{
        RateDeliveryService rateDeliveryService = new RateDeliveryService(this.service, this.scanner);
        CompleteOrder completeOrderCustomer = new CompleteOrder(this.service, this.scanner);
        ChangeAddress changeAddress = new ChangeAddress(this.service, this.scanner);
        while(true) {
            System.out.println("Customer Menu:");
            System.out.println("1. Complete Order");
            System.out.println("2. Rate Delivery Service");
            System.out.println("3. Change Delivery Address");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = 0;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            }catch(InputMismatchException ob)  {
                this.scanner.next();
            }
            switch (choice) {
                case 1:
                    completeOrderCustomer.execute();
                    break;
                case 2:
                    rateDeliveryService.execute();
                    break;
                case 3:
                    changeAddress.execute();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}