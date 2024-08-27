import java.time.LocalDateTime;

public class Order {
    private static int idCounter = 1;
    private int id;
    private Customer customer;
    private LocalDateTime orderDateTime;
    private Product product1;
    private int quantity1;
    private Product product2;
    private int quantity2;
    private String deliveryAddress;
    private Locker locker;
    private Driver driver;
    private String status;
    private int rating;

    public Order(Customer customer, LocalDateTime orderDateTime, Product product1, int quantity1, Product product2, int quantity2, String deliveryAddress, Locker locker, Driver driver) {
        this.id = idCounter++;
        this.customer = customer;
        this.orderDateTime = orderDateTime;
        this.product1 = product1;
        this.quantity1 = quantity1;
        this.product2 = product2;
        this.quantity2 = quantity2;
        this.deliveryAddress = deliveryAddress;
        this.locker = locker;
        this.driver = driver;
        this.status = "Pending";
        this.rating = 0;
    }

    public int getId() {

        return this.id;
    }

    public Customer getCustomer() {

        return this.customer;
    }

    public LocalDateTime getOrderDateTime() {

        return this.orderDateTime;
    }

    public Product getProduct1() {

        return this.product1;
    }

    public int getQuantity1() {

        return this.quantity1;
    }

    public Product getProduct2() {

        return this.product2;
    }

    public int getQuantity2() {

        return this.quantity2;
    }

    public String getDeliveryAddress() {

        return this.deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public Locker getLocker() {

        return this.locker;
    }

    public Driver getDriver() {

        return this.driver;
    }

    public void setDriver(Driver driver) {

        this.driver = driver;
    }

    public String getStatus() {

        return this.status;
    }

    public void setStatus(String status) {

        this.status = status;
    }

    public int getRating() {

        return this.rating;
    }

    public void setRating(int rating) {

        this.rating = rating;
    }
}