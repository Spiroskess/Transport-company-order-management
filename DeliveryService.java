import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DeliveryService {
    private List<Product> products = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private List<Driver> drivers = new ArrayList<>();
    private List<Locker> lockers = new ArrayList<>();
    private List<Order> orders = new ArrayList<>();

    public DeliveryService() {
    }

    // Προσθηκη προιοντος στη λιστα προιοντων
    public void addProduct(Product product) {

        this.products.add(product);
    }

    // Προσθηκη πελατη στη λιστα πελατων
    public void addCustomer(Customer customer) {

        this.customers.add(customer);
    }

    // Προσθηκη οδηγου στη λιστα οδηγων
    public void addDriver(Driver driver) {

        this.drivers.add(driver);
    }

    // Προσθηκη locker στη λιστα locker
    public void addLocker(Locker locker) {

        this.lockers.add(locker);
    }

    // Προσθηκη παραγγελιας στη λιστα παραγγελιων
    public void addOrder(Order order) {

        this.orders.add(order);
    }

    public List<Product> getProducts() {

        return this.products;
    }

    public List<Order> getOrders() {

        return this.orders;
    }

    // Δημιουργια νεας παραγγελιας
    public Order createOrder(Customer customer, LocalDateTime orderDateTime, Product product1, int quantity1, Product product2, int quantity2, String deliveryAddress, Driver driver, boolean useLocker) {
        Locker locker = null;
        if (useLocker) {
            locker = this.getAvailableLocker();
            if (locker == null) {
                System.out.println("No available lockers.");
                return null;
            }
        }

        // Δημιουργια νεας παραγγελιας και προσθηκη στη λιστα παραγγελιων
        Order order = new Order(customer, orderDateTime, product1, quantity1, product2, quantity2, deliveryAddress, locker, driver);
        this.addOrder(order);
        return order;
    }

    // Βρισκει διαθεσιμο locker
    public Locker getAvailableLocker() {
        for (Locker locker : this.lockers) {
            int availableLocker = locker.getAvailableLocker();
            if (availableLocker != -1) {
                locker.occupyLocker(availableLocker);
                return locker;
            }
        }
        return null;
    }

    // Βρισκει πελατη με βαση το ονομα και το επωνυμο
    public Customer findCustomerByName(String firstName, String lastName) {
        for (Customer customer : this.customers) {
            if (customer.getFirstName().equalsIgnoreCase(firstName) && customer.getLastName().equalsIgnoreCase(lastName)) {
                return customer;
            }
        }
        return null;
    }

    // Βρισκει οδηγο με βαση το ονομα και το επωνυμο
    public Driver findDriverByName(String firstName, String lastName) {
        for (Driver driver : this.drivers) {
            if (driver.getFirstName().equalsIgnoreCase(firstName) && driver.getLastName().equalsIgnoreCase(lastName)) {
                return driver;
            }
        }
        return null;
    }

    // Βρισκει παραγγελια με βαση το ID
    public Order findOrderById(int id) {
        for (Order order : this.orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    // Ολοκληρωση Παραγγελιας
    public void completeOrder(int orderId) {
        Order order = this.findOrderById(orderId);
        if (order != null) {
            order.setStatus("Completed");
            if (order.getLocker() != null) {
                order.getLocker().releaseLocker(order.getLocker().getAvailableLocker());
            }
            System.out.println("Order ID: " + order.getId());
            System.out.println("Driver: " + order.getDriver().getFirstName() + " " + order.getDriver().getLastName());
            System.out.println("Delivery Address: " + order.getDeliveryAddress());
            System.out.println("Order Status: " + order.getStatus());
        }
    }

    // Δημιουργια λιστας παραγγελιων ανα οδηγο
    public List<Order> generateOrdersByDriver(Driver driver) {
        List<Order> ordersByDriver = new ArrayList<>();
        for (Order order : this.orders) {
            if (order.getDriver().equals(driver)) {
                ordersByDriver.add(order);
            }
        }
        return ordersByDriver;
    }


    public void changeOrderAddress(int orderId, String newAddress) {
        Order order = this.findOrderById(orderId);
        if (order != null && order.getLocker() == null) {
            order.setDeliveryAddress(newAddress);
        } else {
            System.out.println("Order not found or it's delivered to a locker.");
        }
    }
}
