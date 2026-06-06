import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class GraphicalApplication {
    private JTable table;
    private DefaultTableModel shoppingCartTableModel;
    
    void homeScreen(){
        JFrame frame=new JFrame("Westminster Shopping Centre");
        try {
            frame.setContentPane(new JLabel(new ImageIcon(ImageIO.read(new File("BG.jpg")).getScaledInstance(700, 400, Image.SCALE_SMOOTH))));
        } catch (IOException e) {
            e.printStackTrace();
        }

        JLabel label = new JLabel("Welcome Back!!!");
        label.setBounds(20,50, 600,50);
        Font font = new Font("Brush Script MT", Font.BOLD,42);
        label.setFont(font);
        label.setForeground(Color.WHITE);


//        JLabel labelSecond = new JLabel("Enjoy your Shopping with");
//        labelSecond.setBounds(20,100, 600,50);
//        Font fontSecond = new Font("Brush Script MT", Font.BOLD,31);
//        labelSecond.setFont(fontSecond);
//        labelSecond.setForeground(Color.WHITE);


        JLabel labelMain = new JLabel("Westminster Shopping Centre");
        labelMain.setBounds(20,150, 600,50);
        Font fontMain = new Font("Brush Script MT", Font.BOLD,48);
        labelMain.setFont(fontMain);
        labelMain.setForeground(Color.WHITE);

        JButton button=new JButton("Go Shopping");
        button.setBounds(20,270,220,60);
        Font btnFont = new Font("Arial", Font.PLAIN,18);
        button.setFont(btnFont);
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                mainScreen();
            }
        });

        frame.add(label);
        frame.add(button);
//        frame.add(labelSecond);
        frame.add(labelMain);
        frame.setSize(700,400);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    void mainScreen() {
        JFrame frame = new JFrame("Westminster Shopping Centre");
        JButton addToCartButton, shoppingCartButton;
        JLabel productCategory;


        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.WHITE);

        productCategory = new JLabel("Select Product Category:");

        String[] categories = {"All", "Electronic", "Clothes"};
        JComboBox<String> comboBox = new JComboBox<>(categories);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setOpaque(false);
        centerPanel.add(productCategory);


        addToCartButton = new JButton("Shopping Cart");
        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                  shoppingCartScreen();
            }
        });


        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setOpaque(false);
        leftPanel.add(addToCartButton);


        topPanel.add(centerPanel, BorderLayout.CENTER);
        topPanel.add(leftPanel, BorderLayout.EAST);


        JPanel tablePanel = new JPanel();
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setPreferredSize(new Dimension(frame.getWidth(), 600));
        ArrayList<Product> productArrayList = WestminsterShoppingManager.getProductList();

        String[] columnNames = {"Product ID", "Name", "Category", "Price(£)", "Info"};
//        JTableHeader tableHeader = table.getTableHeader();
//        tableHeader.setDefaultRenderer(new DefaultTableCellRenderer() {
//            @Override
//            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
//                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
//                label.setBackground(Color.BLUE); // Set background color
//                label.setForeground(Color.WHITE); // Set text color
//                label.setFont(label.getFont().deriveFont(Font.BOLD)); // Make text bold
//                label.setBorder(BorderFactory.createEtchedBorder()); // Add border
//                label.setHorizontalAlignment(SwingConstants.CENTER); // Center-align text
//                return label;
//            }
//        });
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setBackground(Color.gray);
                label.setForeground(Color.WHITE);
//                label.setFont(label.getFont().deriveFont(Font.BOLD));
                label.setBorder(BorderFactory.createEtchedBorder());
                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        });



        Object[][] data = {addDataToTable(productArrayList,tableModel)};

        JScrollPane scrollPane = new JScrollPane(table);
        tablePanel.add(scrollPane, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bottomPanel.setPreferredSize(new Dimension(frame.getWidth(), 150));


        JTextArea detailsTextArea = new JTextArea();
        detailsTextArea.setEditable(false);
//        detailsTextArea.setBackground(Color.getColor());
        detailsTextArea.setPreferredSize(new Dimension(250, 100));
        bottomPanel.add(detailsTextArea, BorderLayout.WEST);


        JPanel bottomLeftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomLeftPanel.setOpaque(false);
        bottomLeftPanel.add(detailsTextArea);
        bottomLeftPanel.setPreferredSize(new Dimension(200, 500));




        JButton bottomButton = new JButton("Add to Cart");
        bottomButton.setPreferredSize(new Dimension(150, 50));
        Font btnFont = new Font("Arial", Font.BOLD,14);
        bottomButton.setFont(btnFont);
        bottomButton.setBackground(Color.WHITE);
        bottomButton.setFocusPainted(false);
        bottomButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    String productId = (String) table.getValueAt(selectedRow, 0);
                    String productName = (String) table.getValueAt(selectedRow, 1);
                    String category = (String) table.getValueAt(selectedRow, 2);
                    double price = (double) table.getValueAt(selectedRow, 3);
                    String info = (String) table.getValueAt(selectedRow, 4);

                    if (shoppingCartTableModel == null) {
                        String[] cartColumnNames = {"Product", "Category", "Price"};
                        Object[][] cartData = {};
                        shoppingCartTableModel = new DefaultTableModel(cartData, cartColumnNames);
                    }

                    Object[] rowData = {productName, category, price};
                    shoppingCartTableModel.addRow(rowData);
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a product from the table.");
                }}
        });


        JButton sortButton = new JButton("Sort");
        sortButton.setPreferredSize(new Dimension(150, 50));
        Font btnFontSort = new Font("Arial", Font.BOLD,14);
        sortButton.setFont(btnFontSort);
        sortButton.setBackground(Color.WHITE);
        sortButton.setFocusPainted(false);
        sortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
                table.setRowSorter(sorter);
                ArrayList<RowSorter.SortKey> sortKeys = new ArrayList<>();
                sortKeys.add(new RowSorter.SortKey(1, SortOrder.ASCENDING)); // Replace '1' with the desired column index
                sorter.setSortKeys(sortKeys);
                sorter.sort();
            }
        });

        JPanel bottomRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomRightPanel.setOpaque(false);
        bottomRightPanel.add(bottomButton);
        bottomRightPanel.add(sortButton);


        JComboBox<String> categoryComboBox = new JComboBox<>(new String[]{"All", "electronics", "clothing"});
        categoryComboBox.setBackground(Color.WHITE);
        categoryComboBox.addActionListener(e -> {
            String selectedCategory = (String) categoryComboBox.getSelectedItem();
        
            DefaultTableModel filteredModel = new DefaultTableModel();
            filteredModel.setColumnIdentifiers(columnNames);
            
            if ("All".equals(selectedCategory)) {
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    Object[] rowData = new Object[columnNames.length];
                    for (int j = 0; j < columnNames.length; j++) {
                        rowData[j] = tableModel.getValueAt(i, j);
                    }
                    filteredModel.addRow(rowData);
                }
            } 
            
            else {
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (selectedCategory.equals(tableModel.getValueAt(i, 2))) {
                        Object[] rowData = new Object[columnNames.length];
                        for (int j = 0; j < columnNames.length; j++) {
                            rowData[j] = tableModel.getValueAt(i, j);
                        }
                        filteredModel.addRow(rowData);
                    }
                }
            }
        
            table.setModel(filteredModel);

        });


        JPanel comboPanel = new JPanel();
        comboPanel.add(categoryComboBox);
        centerPanel.add(comboPanel, BorderLayout.NORTH);


        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedRow = table.getSelectedRow();
                    if (selectedRow != -1) {
                        String details = "";
                        for (int col = 0; col < table.getColumnCount(); col++) {
                            Object cellValue = table.getValueAt(selectedRow, col);
                            details += table.getColumnName(col) + ": " + " " + cellValue + "\n";
                        }
                        JLabel bottomHeading = new JLabel("Selected Product - Details");
                        detailsTextArea.setText(details);
                    }
                }
            }
        });


        bottomPanel.add(bottomLeftPanel, BorderLayout.WEST);
        bottomPanel.add(bottomRightPanel, BorderLayout.EAST);


        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(topPanel);
        frame.add(tablePanel);
        frame.add(bottomPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    Object[] addDataToTable(ArrayList<Product> productArrayList, DefaultTableModel tableModel) {
        for (Product product : productArrayList) {
            String productId = product.getProductId();
            String productName = product.getProductName();
            String category = product.getProductCategory();
            double price = product.getPrice();
            int availability = product.getNoOfAvailableItems();
    
            String info = "";
            if (product instanceof Electronics) {
                Electronics electronicsProduct = (Electronics) product;
                info =  electronicsProduct.getBrand() + "," + electronicsProduct.getWarrantyPeriod() + " weeks warranty ";
            } else if (product instanceof Clothing) {
                Clothing clothingProduct = (Clothing) product;
                info =  clothingProduct.getSize() + "," + clothingProduct.getColor();
            }
    
            Object[] row = {productId, productName, category, price, info, availability};
            tableModel.addRow(row);
        }
    
        return new Object[0];
    }


    void shoppingCartScreen() {
        JFrame frame = new JFrame("Shopping Cart");
    
        JPanel tablePanel = new JPanel();
        tablePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setPreferredSize(new Dimension(frame.getWidth(), 600));
    
        String[] columnNames = {"Product", "Category", "Price"};
    
        Object[][] data = new Object[shoppingCartTableModel.getRowCount()][columnNames.length];
        for (int i = 0; i < shoppingCartTableModel.getRowCount(); i++) {
            for (int j = 0; j < columnNames.length; j++) {
                data[i][j] = shoppingCartTableModel.getValueAt(i, j);
            }
        }

        double sum = 0;
        double discount = 0;
        double finalAmount = 0;
        for (int i = 0; i < data.length; i++) {
            sum += (double) data[i][2];
        }
        Map<String, Integer> categoryCounts = new HashMap<>();
        for (int i = 0; i < data.length; i++) {
            String category = "category";
            categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
        }

        boolean appliedDiscount = false;
        for (Map.Entry<String, Integer> entry : categoryCounts.entrySet()) {
            if (entry.getValue() > 3) {
                discount = 0.2 * sum;
                finalAmount = sum -discount;
                appliedDiscount = true;
                break;
            }
        }

        if (appliedDiscount) {
            System.out.println("Total amount: " + finalAmount + " (after 20% discount)");
        } else {
            System.out.println("Total amount: " + sum);
        }


        JTable shoppingCartTable = new JTable(data, columnNames);
    
        JScrollPane scrollPane = new JScrollPane(shoppingCartTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanelCart = new JPanel(new GridLayout(4, 4));
        bottomPanelCart.setBorder(BorderFactory.createEmptyBorder(40, 20, 30, 20));
        bottomPanelCart.setPreferredSize(new Dimension(frame.getWidth(), 300));

        JLabel total = new JLabel("Total:");
        JLabel firstDiscount = new JLabel("First Purchase Discount (10%):");
        JLabel secondDiscount = new JLabel("Three Item Same Category Discount (20%):");
        JLabel finalTotal = new JLabel("Final Total:");

        JLabel totalValue = new JLabel(String.valueOf(sum));
        JLabel firstDiscountValue = new JLabel("-");
        JLabel secondDiscountValue = new JLabel(String.valueOf(discount));
        if (appliedDiscount) {
            secondDiscountValue.setText(String.valueOf(discount));
        } else {
            secondDiscountValue.setText("-");
        }
        JLabel finalTotalValue = new JLabel(String.valueOf(finalAmount));
        if (appliedDiscount) {
            finalTotalValue.setText(String.valueOf(finalAmount));
        } else {
            finalTotalValue.setText(String.valueOf(sum));
        }

        JPanel backBtnPanel = new JPanel();
        backBtnPanel.setPreferredSize(new Dimension(frame.getWidth(), 100));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                mainScreen();
            }
        });
        backBtnPanel.add(backButton);

        bottomPanelCart.add(total);
        bottomPanelCart.add(totalValue);
        bottomPanelCart.add(firstDiscount);
        bottomPanelCart.add(firstDiscountValue);
        bottomPanelCart.add(secondDiscount);
        bottomPanelCart.add(secondDiscountValue);
        bottomPanelCart.add(finalTotal);
        bottomPanelCart.add(finalTotalValue);
    
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.add(tablePanel);
        frame.add(bottomPanelCart);
        frame.add(backBtnPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        frame.setResizable(false);
        frame.setVisible(true);
    }
    
}