import java.util.Scanner;

public class AddCustomer {
    private  DeliveryService service;
    private  Scanner scanner;

    //Constructor που αρχικοποιει την υπηρεσια παραδοσης και το σκανερ
    public AddCustomer(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    //Μεθοδος που κανει την προσθηκη του πελατη
    public void execute() {
        System.out.println("Enter customer details:");
        System.out.print("First Name: ");
        String firstName = this.scanner.nextLine();// Διαβασμα ονοματος πελατη
        System.out.print("Last Name: ");
        String lastName = this.scanner.nextLine(); //Διαβασμα επωνυμου πελατη
        System.out.print("Address: ");
        String address = this.scanner.nextLine(); //Διαβασμα διευθυνσης πελατη
        System.out.print("Email: ");
        String email = this.scanner.nextLine(); //Διαβασμα email πελατη
        //Δημιουργια ενος αντικειμενου πελατη με τα στοιχεια του
        Customer customer = new Customer(firstName, lastName, address, email);
        //Προσθεση του πελατη στην υπηρεσια παραδοσης
        this.service.addCustomer(customer);
        System.out.println("Customer added successfully.");
    }
}
