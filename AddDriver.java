import java.util.InputMismatchException;
import java.util.Scanner;

public class AddDriver {
    private  DeliveryService service;
    private  Scanner scanner;

    //Constructor που αρχικοποιει την υπηρεσια παραδοσης και το σκανερ
    public AddDriver(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }
    //Μεθοδος που κανει την προσθηκη του οδηγου
    public void execute() {
        System.out.println("Enter driver details:");
        System.out.print("First Name: ");
        String firstName = this.scanner.nextLine(); //Διαβαζει το ονομα του οδηγου
        System.out.print("Last Name: ");
        String lastName = this.scanner.nextLine(); //Διαβαζει το επωνυμο του οδηγου
        System.out.print("Address: ");
        String address = this.scanner.nextLine(); //Διαβαζει τη διευθυνση του οδηγου
        System.out.print("Email: ");
        String email = this.scanner.nextLine(); //Διαβαζει το email του οδηγου
        System.out.print("Tin ID: ");
        String tinId = this.scanner.nextLine(); //Διαβαζει το ΑΦΜ του οδηγου
        System.out.print("Vehicle Plate: ");
        String vehiclePlate = this.scanner.nextLine(); //Διαβαζει την πινακιδα κυκλοφοριας του οδηγου
        System.out.print("Delivers to lockers (true/false): ");

        //Διαχειριση εισαγωγης για το αν ο οδηγος παραδιδει σε lockers
        boolean deliversToLockers = false;
        boolean deliversLflag = false;
        do {
            try {
                deliversToLockers = this.scanner.nextBoolean();
                deliversLflag=false;
            } catch (InputMismatchException ob) {
                System.out.println("Wrong input. Try again.");
                scanner.next(); //Καθαριζει το λαθος
                deliversLflag=true;
            }
        }while(deliversLflag);
        System.out.print("Delivers to customer (true/false): ");

        //Διαχειριση εισαγωγης για το αν ο οδηγος παραδιδει σε πελατες
        boolean deliversToCustomer = false;
        boolean deliversCflag = false;
        do {
            try {
                deliversToCustomer = this.scanner.nextBoolean();
                deliversCflag = false;
            }catch(InputMismatchException ob){
                System.out.println("Wrong input. Try again.");
                scanner.next(); //Καθαριζει το λαθος
                deliversCflag = true;
            }
        }while (deliversCflag);
        this.scanner.nextLine(); //Καθαριζει την εισοδο του χρηστη
        //Δημιουργια ενος αντικειμενου οδηγου με τα στοιχεια του
        Driver driver = new Driver(firstName, lastName, address, email, tinId, vehiclePlate, deliversToLockers, deliversToCustomer);
        this.service.addDriver(driver);
        System.out.println("Driver added successfully.");
    }
}