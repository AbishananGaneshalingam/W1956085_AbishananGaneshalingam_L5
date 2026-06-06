import java.io.Serializable;

public abstract class Product implements Serializable {

    private String productId;
    private String productName;
    private String productCategory;
    private int noOfAvailableItems;
    private double price;

    public Product() {
    }

    public Product(String productId, String productName, String productCategory,int noOfAvailableItems, double price) {
        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
        this.noOfAvailableItems = noOfAvailableItems;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public int getNoOfAvailableItems() {
        return noOfAvailableItems;
    }

    public void setNoOfAvailableItems(int noOfAvailableItems) {
        this.noOfAvailableItems = noOfAvailableItems;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "Product Id='" + productId + '\'' +
                ", Product Name='" + productName + '\'' +
                ", Product Category='" + productCategory + '\'' +
                ", No Of Available Items=" + noOfAvailableItems +
                ", Price=" + price +
                '}';
    }
}
