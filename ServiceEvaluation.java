import java.util.List;
import java.util.Scanner;

public class ServiceEvaluation {
    private DeliveryService service;
    private Scanner scanner;

    public ServiceEvaluation(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }
    //Μεθοδος εκτελεσης αξιολογησης
    public void execute() {
        List<Order> orders = service.getOrders(); // Παιρνει τις παραγγελιες απο την υπηρεσια
        // Ελεγχος αν δεν υπαρχουν παραγγελιες
        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        double totalRating = 0.0; // Συνολικη βαθμολογια
        int count = 0; // Μετρηση αξιολογημενων παραγγελιων
        double maxRating = 0.0; // Μεγιστη βαθμολογια
        double minRating = 11.0; // Ελαχιστη βαθμολογια (αρχικοποιειται σε τιμή μεγαλυτερη του 10)
        String maxRatingCustomer = ""; // Πελατης με τη μεγιστη βαθμολογια
        String minRatingCustomer = ""; // Πελατης με την ελαχιστη βαθμολογια

        for (Order order : orders) {
            if (order.getRating() > 0) {
                double rating = order.getRating();
                totalRating += rating;
                count++;

                // Ελεγχει για τη μεγιστη βαθμολογια
                if (rating > maxRating) {
                    maxRating = rating;
                    maxRatingCustomer = order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName();
                }

                // Ελεγχει για τη ελαχιστη βαθμολογια
                if (rating < minRating) {
                    minRating = rating;
                    minRatingCustomer = order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName();
                }
            }
        }

        if (count > 0) {
            double averageRating = totalRating / count;
            System.out.println("Average Rating: " + averageRating);
            System.out.println("Highest Rating: " + maxRating + " by " + maxRatingCustomer);
            System.out.println("Lowest Rating: " + minRating + " by " + minRatingCustomer);
        } else {
            System.out.println("No ratings available.");
        }
    }
}