public class Product {
    private String barcode;
    private String name;
    private String category;
    private String brand;

    public Product(String barcode, String name, String category, String brand) {
        this.barcode = barcode;
        this.name = name;
        this.category = category;
        this.brand = brand;
    }

    public String getBarcode() {

        return this.barcode;
    }

    public String getName() {

        return this.name;
    }

    public String getCategory() {

        return this.category;
    }

    public String getBrand() {

        return this.brand;
    }

    @Override
    public String toString() {
        return "Barcode=" + "'" + this.barcode +"'" +
                ", Name=" + "'" +  this.name + "'" +
                ", Category=" + "'" + this.category + "'" +
                ", Brand=" + "'" + this.brand + "'";
    }
}
