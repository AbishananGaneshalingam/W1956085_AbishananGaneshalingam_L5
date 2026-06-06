import java.io.Serializable;

public class Clothing extends Product implements Serializable {

    private String color;
    private String size;

    public Clothing(String color, String size) {
        this.color = color;
        this.size = size;
    }

    public Clothing(String productId, String productName, String productCategory, int noOfAvailableItems, double price, String color, String size) {
        super(productId, productName, productCategory, noOfAvailableItems, price);
        this.color = color;
        this.size = size;
    }

    public Clothing(String productId, String productName, double price, String size, String color) {
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return "Clothing{" +
                "Color='" + color + '\'' +
                ", Size='" + size + '\'' +
                '}';
    }
}
