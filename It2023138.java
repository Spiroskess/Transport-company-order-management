import java.util.InputMismatchException;
import java.util.Scanner;

public class It2023138 {
    public It2023138() {
    }

    public static void main(String[] args) throws InputMismatchException{
        DeliveryService service = new DeliveryService();
        Scanner scanner = new Scanner(System.in);
        AdminMenu adminMenu = new AdminMenu(service, scanner);
        CustomerMenu customerMenu = new CustomerMenu(service, scanner);
        DriverMenu driverMenu = new DriverMenu(service, scanner);

        while(true) {
            System.out.println("Select user type:");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Driver");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = 0;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            }catch(InputMismatchException ob){
                scanner.next();
            }
            switch (choice) {
                case 1:
                    adminMenu.showMenu();
                    break;
                case 2:
                    customerMenu.showMenu();
                    break;
                case 3:
                    driverMenu.showMenu();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}