import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ConsoleApplication {

    static WestminsterShoppingManager westminsterShoppingManager = new WestminsterShoppingManager();
    static Scanner MANGER_INPUT = new Scanner(System.in);


    public static void main(String[] args) throws IOException {

        try {
            westminsterShoppingManager.loadData("File.txt");
            // westminsterShoppingManager.productsItem();

            // westminsterShoppingManager.loadData("Product.txt");
            System.out.println("Loading Successfull");
        }
        catch (Exception e){
            System.out.println("Loading UnSuccessfull");

        }

        displayMenu:
        while (true) {

            displayMenu();
            int userInput = 0;

            try {
                userInput=Integer.parseInt(MANGER_INPUT.next());

            }catch (Exception e ){
            }

            switch (userInput){
                case 1:
                    addProduct();
                    break;

                case 2:
                    removeProduct();
                    break;

                case 3:
                    displayAllProducts();
                    break;


                case 4:
                    GraphicalApplication guiComponents = new GraphicalApplication();
                    guiComponents.homeScreen();
                    break;

                case 5:
                    westminsterShoppingManager.save(new File("File.txt"));
                    break;

                case 6:
                    System.out.println("Thank You using the Application!!!");
                    System.out.println("See you again!!!");
                    System.exit(0);
                    break displayMenu;

                default:
                    System.out.println("You've Selected an Invalid Option. Please Try Again!");
            }
        }

    }

    public static void displayMenu() {

        System.out.println("\n"+"1: Add New Product to the Shop");
        System.out.println("\n"+"2: Delete a Product From the Shop");
        System.out.println("\n"+"3: List all the Products");
        System.out.println("\n"+"4: Open GUI Application");
        System.out.println("\n"+"5: Save Products");
        System.out.println("\n"+"6: Exit the Program");
        System.out.print("\n"+"Please select an option from the menu: ");
    }


    private static void addProduct() throws IOException {
        System.out.println("---Enter product details---");
        System.out.println();
        System.out.print("Product ID: ");
        String productId = MANGER_INPUT.next();
        
        // Consume newline
        MANGER_INPUT.nextLine();
        
        System.out.print("Product Name: ");
        String productName = MANGER_INPUT.next();
        System.out.print("Available Items: ");
        int availableItems = MANGER_INPUT.nextInt();
        System.out.print("Price: ");
        double price = MANGER_INPUT.nextDouble();
    
        System.out.print("Is it an Electronics or Clothing product? ");
        
        // Consume newline
        MANGER_INPUT.nextLine();
        
        String productCategory = MANGER_INPUT.nextLine().trim();
        String type = productCategory.toLowerCase();
    
        if (type.equals("clothing")) {

            System.out.print("Size: ");
            String size = MANGER_INPUT.next();

            System.out.print("Color: ");
            String color = MANGER_INPUT.next();
            westminsterShoppingManager.addProduct(new Clothing(productId, productName, productCategory, availableItems, price, size, color));
        } else if (type.equals("electronics")) {
            System.out.print("Brand: ");
            String brand = MANGER_INPUT.next();
            System.out.print("Warranty Period (in months): ");
            int warrantyPeriod = MANGER_INPUT.nextInt();
            
            // Consume newline
            MANGER_INPUT.nextLine();
            
            westminsterShoppingManager.addProduct(new Electronics(productId, productName, productCategory, availableItems, price, warrantyPeriod, brand));
        } else {
            System.out.println("Invalid product type.");
        }
    }
    
    

    private static void removeProduct() {
        Scanner MANGER_INPUT = new Scanner(System.in);
        System.out.print("Enter Product ID to remove: ");
        String productId = MANGER_INPUT.nextLine();
        westminsterShoppingManager.deleteProduct(productId);
    }


    private static void displayAllProducts(){
        westminsterShoppingManager.listAllProducts();
    }

}
