public class Driver extends Person{
    private  String tinId;
    private  String vehiclePlate;
    private  boolean deliversToLockers;
    private  boolean deliversToCustomer;

    public Driver(String firstName, String lastName, String address, String email, String tinId, String vehiclePlate, boolean deliversToLockers, boolean deliversToCustomer) {
        super(firstName, lastName, address, email);
        this.tinId = tinId;
        this.vehiclePlate = vehiclePlate;
        this.deliversToLockers = deliversToLockers;
        this.deliversToCustomer = deliversToCustomer;
    }

    public void setTinId(String tinId) {
        this.tinId = tinId;
    }

    public void setVehiclePlate(String vehiclePlate) {
        this.vehiclePlate = vehiclePlate;
    }

    public void setDeliversToLockers(boolean deliversToLockers) {
        this.deliversToLockers = deliversToLockers;
    }

    public void setDeliversToCustomer(boolean deliversToCustomer) {
        this.deliversToCustomer = deliversToCustomer;
    }

    public String getTinId() {

        return this.tinId;
    }

    public String getVehiclePlate() {

        return this.vehiclePlate;
    }

    public boolean isDeliversToLockers() {

        return this.deliversToLockers;
    }

    public boolean isDeliversToCustomer() {

        return this.deliversToCustomer;
    }
}
