import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class WestminsterShoppingManager implements ShoppingManager{

    private static ArrayList<Product> productsList = new ArrayList<>();
    private static final int SLOTS = 50;


    @Override
    public void addProduct(Product product) throws IOException {
        for (Product products: productsList) {
            if (product.equals(products)){
                System.out.println(product.getProductName() + " " + " is detected already in the inventory");
                System.out.println("Please try anything new");
            }
        }

        if (productsList.size() == SLOTS){
            System.out.println("We are Sorry!!!");
            System.out.println("You reached the maximum slots");
        }
        else {
            productsList.add(product);
        }
    }

    @Override
    public void listAllProducts() {
        if (productsList.isEmpty()) {
            System.out.println("Oops! Looks like you don't have any product in the inventory");
        } else {
            System.out.println("==== Here is your List of products =====");
            for (Product product : productsList) {
                System.out.println("-------------------------------------------------------");
                System.out.println("Product Id:" + "  " + product.getProductId());
                System.out.println("Product Name:" + "  " + product.getProductName());
                System.out.println("Product Category:" + "  " + product.getProductCategory());
                System.out.println("Product Price:" + "  " + product.getPrice());
                System.out.println("Available Products:" + "  " + product.getNoOfAvailableItems());
            }
        }
    }
    @Override
    public void deleteProduct(String productId) {
        if (productsList.isEmpty()) {
        System.out.println("Oops! Looks like you don't have any product in the inventory");
    } else {
        boolean found = false;

        for (Product product : productsList) {
            if (product.getProductId().equals(productId)) {
                found = true;
                productsList.remove(product);
                System.out.println("Product has beenremoved successfully!");
                break;
            }
        }
        if (!found) {
            System.out.println("Oops! We could not found the Product!");
            }
        }
    }


    @Override
    public void save(File save) throws IOException{
        try {
            FileOutputStream fileInputStream = new FileOutputStream(save);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileInputStream);
            for (Product product: productsList) {
                objectOutputStream.writeObject(product);
            }
            objectOutputStream.flush();
            fileInputStream.close();
            objectOutputStream.close();
            System.out.println("Success");
        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    @Override
    public void loadData(String myFileName) throws IOException, ClassNotFoundException{
        FileInputStream fileInputStream = new FileInputStream(myFileName);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

        for (;;){
            // Product product = null;

            try {
                Product product1 = (Product) objectInputStream.readObject();
                productsList.add(product1);

            } catch (EOFException e) {
                break;
            }

        }
        fileInputStream.close();
        objectInputStream.close();
        System.out.println("Data read successfully");
    }

    public static ArrayList<Product> getProductList() {
        return productsList;
    }
}

 