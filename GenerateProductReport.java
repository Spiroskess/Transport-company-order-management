import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class GenerateProductReport {
    private DeliveryService service;
    private Scanner scanner;

    public GenerateProductReport(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void execute() {
        displayAvailableProducts();
        System.out.println("Generate Report by:");
        System.out.println("1. Barcode");
        System.out.println("2. Category");
        System.out.print("Enter your choice: ");
        int choice = 0;
        try {
            choice = this.scanner.nextInt();
            this.scanner.nextLine();
        }catch (InputMismatchException ob){
            scanner.next();
        }
        switch (choice) {
            case 1:
                generateReportByBarcode();
                break;
            case 2:
                generateReportByCategory();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private void generateReportByBarcode() {
        System.out.print("Enter barcode: ");
        String barcode = scanner.nextLine();
        int totalQuantity = 0;
        int orderCount = 0;

        for (Order order : service.getOrders()) {
            if (order.getProduct1().getBarcode().equals(barcode)) {
                totalQuantity += order.getQuantity1();
                orderCount++;
            }
            if (order.getProduct2() != null && order.getProduct2().getBarcode().equals(barcode)) {
                totalQuantity += order.getQuantity2();
                orderCount++;
            }
        }

        System.out.println("Report by Barcode:");
        System.out.println("Barcode: " + barcode);
        System.out.println("Total Orders: " + orderCount);
        System.out.println("Total Quantity: " + totalQuantity);
    }

    private void generateReportByCategory() {
        System.out.println("Enter category: ");
        String category = scanner.nextLine();
        int totalQuantity = 0;
        int orderCount = 0;

        for (Order order : service.getOrders()) {
            if (order.getProduct1().getCategory().equals(category)) {
                totalQuantity += order.getQuantity1();
                orderCount++;
            }
            if (order.getProduct2() != null && order.getProduct2().getCategory().equals(category)) {
                totalQuantity += order.getQuantity2();
                orderCount++;
            }
        }

        System.out.println("Report by Category:");
        System.out.println("Category: " + category);
        System.out.println("Total Orders: " + orderCount);
        System.out.println("Total Quantity: " + totalQuantity);
    }
    private void displayAvailableProducts() {
        System.out.println("Available products:");
        List<Product> products = service.getProducts();
        if (products == null || products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }
}