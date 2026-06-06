import java.io.File;
import java.io.IOException;

public interface ShoppingManager {

    void addProduct(Product product) throws IOException;

    void listAllProducts();

    void deleteProduct(String productName) throws IOException;

    void save(File save) throws IOException;

    void loadData(String loadData) throws IOException, ClassNotFoundException;


}
