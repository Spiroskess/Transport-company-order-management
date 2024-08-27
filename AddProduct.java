import java.util.Scanner;

public class AddProduct {
    private  DeliveryService service;
    private  Scanner scanner;

    //Constructor που αρχικοποιει την υπηρεσια παραδοσης και το σκανερ
    public AddProduct(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    //Μεθοδος που κανει την προσθηκη του προιοντος
    public void execute() {
        System.out.println("Enter product details:");
        System.out.print("Barcode: ");
        String barcode = this.scanner.nextLine(); //Διαβαζει το barcode του προιοντος
        System.out.print("Name: ");
        String name = this.scanner.nextLine(); //Διαβαζει το ονομα του προιοντος
        System.out.print("Category: ");
        String category = this.scanner.nextLine(); //Διαβαζει την κατηγορια του προιοντος
        System.out.print("Brand: ");
        String brand = this.scanner.nextLine(); //Διαβαζει την μαρκα του προιοντος
        //Δημιουργια ενος αντικειμενου Product με τα στοιχεια του
        Product product = new Product(barcode, name, category, brand);
        //Προσθηκη του προιοντος στην υπηρεσια παραδοσης
        this.service.addProduct(product);
        System.out.println("Product added successfully."); // Μηνυμα επιτυχιας στον χρηστη
    }
}