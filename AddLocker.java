import java.util.InputMismatchException;
import java.util.Scanner;

public class AddLocker {
    private  DeliveryService service;
    private  Scanner scanner;

    //Constructor που αρχικοποιει την υπηρεσια παραδοσης και το σκανερ
    public AddLocker(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }
    //Μεθοδος που κανει την προσθηκη του locker
    public void execute() {
        System.out.println("Enter locker details:");
        System.out.print("Address: ");
        String address = this.scanner.nextLine(); //Διαβασμα της διευθυνσης του locker
        System.out.print("Number of lockers: ");
        //Διαχειριση εισαγωγης για τον αριθμο των lockers
        int numberOfLockers = 0;
        boolean lockerflag = false;
        do {
            //το try and catch χρησιμοποιειται για την αποφυγη εισαγωγης μη αποδεκτικης απαντησης απο τον χρηστη
            try {
                numberOfLockers = this.scanner.nextInt(); //Διαβασμα τον αριθμο των lockers
                this.scanner.nextLine(); //Καθαριζει το buffer του scanner
                lockerflag = false;
            } catch (InputMismatchException ob) {
                scanner.next(); //Καθαριζει το λαθος
                System.out.println("Invalid input. Try again."); //Ενημερωση του χρηστη για το λαθος
                lockerflag = true;
            }
        }while (lockerflag);
        //Δημιουργια ενος αντικειμενου locker με τα στοιχεια του
        Locker locker = new Locker(address, numberOfLockers);
        this.service.addLocker(locker); // Προσθηκη του locker στην υπηρεσια
        System.out.println("Locker added successfully."); //Μηνυμα επιτυχιας στον χρηστη
    }
}