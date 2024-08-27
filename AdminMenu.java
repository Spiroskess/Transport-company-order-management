import java.util.InputMismatchException;
import java.util.Scanner;

public class AdminMenu {
    private  DeliveryService service;
    private  Scanner scanner;

    //Constructor που αρχικοποιει την υπηρεσια παραδοσης και το σκανερ
    public AdminMenu(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    //Μεθοδος που εμφανιζει το μενου και διαχειριζεται τις επιλογες του χρηστη
    public void showMenu() {
        //Δημιουργια αντικειμενων για καθε λειτουργια διαχειρισης
        AddProduct addProduct = new AddProduct(this.service, this.scanner);
        AddCustomer addCustomer = new AddCustomer(this.service, this.scanner);
        AddDriver addDriver = new AddDriver(this.service, this.scanner);
        AddLocker addLocker = new AddLocker(this.service, this.scanner);
        CreateOrder createOrder = new CreateOrder(this.service, this.scanner);
        ChangeDriver changeDriver = new ChangeDriver(this.service, this.scanner);
        AdminSearchOrder adminSearchOrder = new AdminSearchOrder(this.service, this.scanner);
        GenerateProductReport generateProductReport = new GenerateProductReport(this.service, this.scanner);
        OrdersPerDriver ordersPerDriver = new OrdersPerDriver(this.service, this.scanner);
        ServiceEvaluation serviceEvaluation = new ServiceEvaluation(this.service, this.scanner);

        while(true) {
            // Εμφανιση μενου επιλογων
            System.out.println("Admin Menu:");
            System.out.println("1. Add Product");
            System.out.println("2. Add Customer");
            System.out.println("3. Add Driver");
            System.out.println("4. Add Locker");
            System.out.println("5. Create Order");
            System.out.println("6. Change Driver");
            System.out.println("7. Search Order");
            System.out.println("8. Generate Product Report");
            System.out.println("9. The Number Of Orders Per Driver ");
            System.out.println("10. Service Evaluation");
            System.out.println("11. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = 0;
            try {
                choice = this.scanner.nextInt();
                this.scanner.nextLine(); //Καθαριζει το buffer
            }catch (InputMismatchException ob){
                scanner.next();
            }
            //Εκτελεση λειτουργιας συμφωνα με την επιλογη του χρηστη
            switch (choice) {
                case 1:
                    addProduct.execute(); //Εκτελει την προσθηκη προιοντος
                    break;
                case 2:
                    addCustomer.execute(); //Εκτελει την προσθηκη πελατη
                    break;
                case 3:
                    addDriver.execute(); //Εκτελει την προσθηκη οδηγου
                    break;
                case 4:
                    addLocker.execute(); //Εκτελει την προσθηκη locker
                    break;
                case 5:
                    createOrder.execute(); //Εκτελει την δημιουργια παραγγελιας
                    break;
                case 6:
                    changeDriver.execute(); //Εκτελει την αλλαγη οδηγου
                    break;
                case 7:
                    adminSearchOrder.execute(); //Εκτελει την αναζητηση παραγγελιας
                    break;
                case 8:
                    generateProductReport.execute(); //Εκτελει τη εμφανιση αναφορας προιοντων
                    break;
                case 9:
                    ordersPerDriver.execute(); //Εκτελει την αναφορα παραγγελιων ανα οδηγο
                    break;
                case 10:
                    serviceEvaluation.execute(); //Εκτελει την εμφανιση αξιολογησης της υπηρεσιας
                    break;
                case 11:
                    return; //Επιστρεφει στο κυριο μενου
                default:
                    System.out.println("Invalid choice. Please try again."); //Ενημερωση χρηστη για λαθος επιλογη
            }
        }
    }
}