import java.time.LocalDateTime;
import java.util.*;

public class CreateOrder {
    private  DeliveryService service;
    private  Scanner scanner;

    public CreateOrder(DeliveryService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void execute() throws InputMismatchException {
        System.out.println("Enter order details:");
        System.out.print("Customer First Name: ");
        String firstName = this.scanner.nextLine();
        System.out.print("Customer Last Name: ");
        String lastName = this.scanner.nextLine();
        Customer customer = this.service.findCustomerByName(firstName, lastName);
        if (customer == null) {
            System.out.println("Customer not found.");
        } else {
            LocalDateTime orderDateTime = LocalDateTime.now();
            System.out.println("Select first product:");
            Product product1 = this.selectProduct();
            if (product1 == null) {
                System.out.println("Product not found.");
            } else {
                System.out.print("Quantity: ");
                int quantity1 = this.scanner.nextInt();
                this.scanner.nextLine();

                Product product2 = null;
                int quantity2 = 0;
                boolean secondProductFlag;
                do {
                    System.out.print("Do you want to add a second product? (Yes/No): ");
                    String addSecondProduct = this.scanner.nextLine();
                    if (addSecondProduct.equalsIgnoreCase("yes")) {
                        System.out.println("Select second product:");
                        product2 = this.selectProduct();
                        if (product2 == null) {
                            System.out.println("Product not found.");
                            return;
                        }

                        System.out.print("Quantity: ");
                        quantity2 = this.scanner.nextInt();
                        this.scanner.nextLine();
                        secondProductFlag = false;
                    }else if (addSecondProduct.equalsIgnoreCase("no")){
                        break;
                    }else {
                        System.out.println("Invalid input. Try again.");
                        secondProductFlag = true;
                    }
                }while(secondProductFlag);

                String deliveryAddress = customer.getAddress();
                System.out.print("Driver First Name: ");
                String driverFirstName = this.scanner.nextLine();
                System.out.print("Driver Last Name: ");
                String driverLastName = this.scanner.nextLine();
                Driver driver = this.service.findDriverByName(driverFirstName, driverLastName);
                if (driver == null) {
                    System.out.println("Driver not found.");
                } else {
                    System.out.print("Use locker for delivery? (true/false): ");
                    boolean useLocker=false;
                    boolean lockerFlag;
                    do{
                        try {
                            useLocker = this.scanner.nextBoolean();
                            this.scanner.nextLine();
                            lockerFlag=false;
                        }catch(Exception ob){
                            System.out.println("Wrong input. Try again.");
                            scanner.next();
                            lockerFlag=true;
                        }
                    }while(lockerFlag);
                    Order order = this.service.createOrder(customer, orderDateTime, product1, quantity1, product2, quantity2, deliveryAddress, driver, useLocker);
                    if (order != null) {
                        System.out.println("Order created successfully.");
                        System.out.println("Order ID: " + order.getId());
                        System.out.println("Time of order placement: " + orderDateTime);
                        System.out.println("Customer: " + order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName());
                        System.out.println("Driver: " + order.getDriver().getFirstName() + " " + order.getDriver().getLastName());
                        if (order.getLocker() != null) {
                            System.out.println("Locker Address: " + order.getLocker().getAddress());
                            System.out.println("Locker Number: " + order.getLocker().getAvailableLocker());
                        }
                    } else {
                        System.out.println("Failed to create order.");
                    }
                }
            }
        }
    }

    private Product selectProduct() {
        System.out.println("Available products:");
        List<Product> products = this.service.getProducts();

        if (products == null || products.isEmpty()) {
            System.out.println("No products available.");
            return null;
        }

        for (Product product : products) {
            System.out.println(product);
        }

        System.out.print("Enter product barcode: ");
        String barcode = this.scanner.nextLine();

        for (Product product : products) {
            if (product.getBarcode().equals(barcode)) {
                return product;
            }
        }
        return null;
    }
}