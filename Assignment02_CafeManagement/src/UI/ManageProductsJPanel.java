/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 * Implement product CRUD with price/stock validation and table updates
 */
package UI;


import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Model.Product;
import Model.ProductDirectory;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JComboBox;
/**
 *
 * @author  rithwikvarma
 */
public class ManageProductsJPanel extends javax.swing.JPanel {
    
    private ProductDirectory productDirectory;
    private Product selectedProduct = null;

    private static final String[] CATEGORY_OPTIONS = {"Coffee", "Tea", "Pastry", "Sandwich", "Other"};

    public ManageProductsJPanel(ProductDirectory pd) {
        this.productDirectory = pd;
        initComponents();
        populateCategoryComboBox();
        populateTable();
        // Add listener to table selection
        jTableProducts.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && jTableProducts.getSelectedRow() != -1) {
                    loadSelectedProduct();
                }
            }
        });
    }
    
    private void populateCategoryComboBox() {
        // Safe access now that initialization is guaranteed by the fixed variable declaration
        ((JComboBox<String>) jComboBoxProducts).setModel(new DefaultComboBoxModel<>(CATEGORY_OPTIONS));
    }
    
    public void populateTable() {
        DefaultTableModel model = (DefaultTableModel) jTableProducts.getModel();
        model.setRowCount(0); // Clear existing rows

        for (Product product : productDirectory.getProductList()) {
            Object[] row = new Object[6];
            row[0] = product.getProductId();
            row[1] = product.getProductName();
            row[2] = product.getCategory();
            row[3] = product.getPrice();
            row[4] = product.getQuantity();
            row[5] = product.getPreparationTime();
            model.addRow(row);
        }
    }       
    
    private void clearFields() {
        fieldProductID.setText("");
        fieldProductName.setText("");
        fieldPrice.setText("");
        fieldQuantity.setText("");
        fieldPreparationTime.setText("");
        jComboBoxProducts.setSelectedIndex(0);
        fieldProductID.setEditable(true); // Allow ID editing for new products
        selectedProduct = null;
        jTableProducts.clearSelection();
    }

    private Product validateAndCreateProduct() {
        // Get and trim inputs
        String id = fieldProductID.getText().trim();
        String name = fieldProductName.getText().trim();
        
        // FIX: The error originated here. Since jComboBoxCategory is now guaranteed to be non-null, this is safe.
        String category = (String) jComboBoxProducts.getSelectedItem();
        
        String priceStr = fieldPrice.getText().trim();
        String quantityStr = fieldQuantity.getText().trim();
        String prepTimeStr = fieldPreparationTime.getText().trim();

        // --- 1. Mandatory Checks ---
        if (id.isEmpty() || name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty() || prepTimeStr.isEmpty() || category == null) {
            JOptionPane.showMessageDialog(this, "All fields are REQUIRED.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        // --- 2. Data Type and Format Validation ---
        double price;
        int quantity, prepTime;
        
        try {
            price = Double.parseDouble(priceStr);
            if (price <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        
        try {
            quantity = Integer.parseInt(quantityStr);
            if (quantity < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a non-negative integer.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        try {
            prepTime = Integer.parseInt(prepTimeStr);
            if (prepTime <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preparation Time must be a positive integer (in minutes).", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        return new Product(id, name, category, price, quantity, prepTime);
    }
    
    private void loadSelectedProduct() {
        int selectedRow = jTableProducts.getSelectedRow();
        if (selectedRow >= 0) {
            DefaultTableModel model = (DefaultTableModel) jTableProducts.getModel();
            String productId = model.getValueAt(selectedRow, 0).toString();

            selectedProduct = productDirectory.findProductById(productId);

            if (selectedProduct != null) {
                fieldProductID.setText(selectedProduct.getProductId());
                fieldProductName.setText(selectedProduct.getProductName());
                fieldPrice.setText(String.valueOf(selectedProduct.getPrice()));
                fieldQuantity.setText(String.valueOf(selectedProduct.getQuantity()));
                fieldPreparationTime.setText(String.valueOf(selectedProduct.getPreparationTime()));
                
                // FIX 4: Use the correct component name: jComboBoxProducts
                jComboBoxProducts.setSelectedItem(selectedProduct.getCategory()); 

                fieldProductID.setEditable(false);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMngProducts = new javax.swing.JLabel();
        lblProductID = new javax.swing.JLabel();
        lblProductName = new javax.swing.JLabel();
        lblCategory = new javax.swing.JLabel();
        lblPrice = new javax.swing.JLabel();
        lblQuantity = new javax.swing.JLabel();
        lblPreparationTime = new javax.swing.JLabel();
        fieldProductID = new javax.swing.JTextField();
        fieldProductName = new javax.swing.JTextField();
        fieldQuantity = new javax.swing.JTextField();
        fieldPrice = new javax.swing.JTextField();
        fieldPreparationTime = new javax.swing.JTextField();
        btnAddProduct = new javax.swing.JButton();
        btnUpdateProduct = new javax.swing.JButton();
        btnDeleteProduct = new javax.swing.JButton();
        btnClearProduct = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableProducts = new javax.swing.JTable();
        jComboBoxProducts = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(255, 204, 204));
        setMinimumSize(new java.awt.Dimension(535, 485));
        setPreferredSize(new java.awt.Dimension(535, 485));

        lblMngProducts.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        lblMngProducts.setText("Manage Products");

        lblProductID.setText("Product ID");

        lblProductName.setText("Product Name");

        lblCategory.setText("Category");

        lblPrice.setText("Price");

        lblQuantity.setText("Quantity");

        lblPreparationTime.setText("Preparation Time");

        fieldProductID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fieldProductIDActionPerformed(evt);
            }
        });

        fieldPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fieldPriceActionPerformed(evt);
            }
        });

        btnAddProduct.setBackground(new java.awt.Color(255, 255, 204));
        btnAddProduct.setText("Add");
        btnAddProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddProductActionPerformed(evt);
            }
        });

        btnUpdateProduct.setBackground(new java.awt.Color(255, 255, 204));
        btnUpdateProduct.setText("Update");
        btnUpdateProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateProductActionPerformed(evt);
            }
        });

        btnDeleteProduct.setBackground(new java.awt.Color(255, 255, 204));
        btnDeleteProduct.setText("Delete");
        btnDeleteProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteProductActionPerformed(evt);
            }
        });

        btnClearProduct.setBackground(new java.awt.Color(255, 255, 204));
        btnClearProduct.setText("Clear");
        btnClearProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearProductActionPerformed(evt);
            }
        });

        jTableProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Category", "Price", "Quantity", "Prep Time"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTableProducts);

        jComboBoxProducts.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Coffee", "Tea", "Pastry", "Sandwich" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(146, 146, 146)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblQuantity)
                            .addComponent(lblCategory)
                            .addComponent(lblPrice)
                            .addComponent(lblPreparationTime)
                            .addComponent(lblProductName)
                            .addComponent(lblProductID))
                        .addGap(45, 45, 45)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(fieldPreparationTime)
                            .addComponent(fieldPrice)
                            .addComponent(fieldQuantity)
                            .addComponent(fieldProductName)
                            .addComponent(fieldProductID)
                            .addComponent(jComboBoxProducts, 0, 98, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(btnAddProduct)
                        .addGap(36, 36, 36)
                        .addComponent(btnUpdateProduct)
                        .addGap(38, 38, 38)
                        .addComponent(btnDeleteProduct)
                        .addGap(44, 44, 44)
                        .addComponent(btnClearProduct))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(200, 200, 200)
                        .addComponent(lblMngProducts)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 493, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblMngProducts)
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fieldProductID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblProductID))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fieldProductName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblProductName))
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCategory)
                    .addComponent(jComboBoxProducts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fieldQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblQuantity))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fieldPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fieldPreparationTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPreparationTime))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddProduct)
                    .addComponent(btnUpdateProduct)
                    .addComponent(btnDeleteProduct)
                    .addComponent(btnClearProduct))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void fieldProductIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fieldProductIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fieldProductIDActionPerformed

    private void fieldPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fieldPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fieldPriceActionPerformed

    private void btnAddProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddProductActionPerformed
        Product newProductData = validateAndCreateProduct();
        if (newProductData != null) {
            // Check for unique ID before adding
            if (productDirectory.findProductById(newProductData.getProductId()) != null) {
                JOptionPane.showMessageDialog(this, "Product ID already exists. Please use a unique ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            productDirectory.addProduct(newProductData);
            JOptionPane.showMessageDialog(this, "Product added successfully!");
            clearFields();
            populateTable();
        }
    }//GEN-LAST:event_btnAddProductActionPerformed

    private void btnUpdateProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateProductActionPerformed
        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(this, "Please select a product from the table to update.", "Selection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate new data
        Product updatedData = validateAndCreateProduct();
        
        if (updatedData != null) {
            // Update the selected product object directly (ID stays the same)
            selectedProduct.setProductName(updatedData.getProductName());
            selectedProduct.setCategory(updatedData.getCategory());
            selectedProduct.setPrice(updatedData.getPrice());
            selectedProduct.setQuantity(updatedData.getQuantity());
            selectedProduct.setPreparationTime(updatedData.getPreparationTime());
            
            JOptionPane.showMessageDialog(this, "Product updated successfully!");
            clearFields();
            populateTable();
        }
    }//GEN-LAST:event_btnUpdateProductActionPerformed

    private void btnDeleteProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteProductActionPerformed
        int selectedRow = jTableProducts.getSelectedRow();
        
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete.", "Selection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete the selected product?", 
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String idToDelete = fieldProductID.getText(); // Use the loaded ID
            Product productToDelete = productDirectory.findProductById(idToDelete);
            
            if (productToDelete != null) {
                 productDirectory.deleteProduct(productToDelete);
                 JOptionPane.showMessageDialog(this, "Product deleted successfully!", "Deletion Success", JOptionPane.INFORMATION_MESSAGE);
                 clearFields();
                 populateTable();
            }
        }
    }//GEN-LAST:event_btnDeleteProductActionPerformed

    private void btnClearProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearProductActionPerformed
        // TODO add your handling code here:
        clearFields();
    }//GEN-LAST:event_btnClearProductActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProduct;
    private javax.swing.JButton btnClearProduct;
    private javax.swing.JButton btnDeleteProduct;
    private javax.swing.JButton btnUpdateProduct;
    private javax.swing.JTextField fieldPreparationTime;
    private javax.swing.JTextField fieldPrice;
    private javax.swing.JTextField fieldProductID;
    private javax.swing.JTextField fieldProductName;
    private javax.swing.JTextField fieldQuantity;
    private javax.swing.JComboBox<String> jComboBoxProducts;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableProducts;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JLabel lblMngProducts;
    private javax.swing.JLabel lblPreparationTime;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblProductID;
    private javax.swing.JLabel lblProductName;
    private javax.swing.JLabel lblQuantity;
    // End of variables declaration//GEN-END:variables

}
