import java.io.Serializable;

public class Electronics extends Product implements Serializable {

    private int warrantyPeriod;
    private String brand;

    public Electronics(int warrantyPeriod, String brand) {
        this.warrantyPeriod = warrantyPeriod;
        this.brand = brand;
    }


    public Electronics(String productId, String productName, String productCategory, int noOfAvailableItems, double price, int warrantyPeriod, String brand) {
        super(productId, productName, productCategory,noOfAvailableItems, price);
        this.warrantyPeriod = warrantyPeriod;
        this.brand = brand;
    }

    public Electronics(String productId, String productName, double price, int warrantyPeriod, String brand) {
    }

    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }

    public void setWarrantyPeriod(int warrantyPeriod) {
        this.warrantyPeriod = warrantyPeriod;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String toString() {
        return "Electronics{" +
                "Warranty Period=" + warrantyPeriod +
                ", Brand='" + brand + '\'' +
                '}';
    }
}
