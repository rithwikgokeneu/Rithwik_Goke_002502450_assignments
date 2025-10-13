/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package UI.customer;

import Model.Book;
import Model.Branch;
import Model.Customer;
import Model.Library;
import Model.LibrarySystem;
import Model.RentalRecord;
import Model.UserAccount;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;


/**
 *
 * @author rithwikvarma
 */
public class CustomerWorkAreaJPanel extends javax.swing.JPanel {

    private JPanel container;
    private LibrarySystem system;
    private UserAccount account;
    private Map<String, Branch> branchMap = new HashMap<>();
    
    /**
     * Creates new form CustomerWorkAreaJPanel
     */
    public CustomerWorkAreaJPanel(JPanel container, LibrarySystem system, UserAccount account) {
        initComponents();
        this.container = container; 
        this.system = system; 
        this.account = account;
        
        
        setupBranchCombo();
        setupBrowseTab();
        setupReturnTab();
        populateHistoryTable();

        

    cmbBranch.addActionListener(e -> populateBrowseTable());
    btnRent.addActionListener(e -> onRentBook());
    btnBrowseLogout.addActionListener(e -> onLogout());
    }
    
    private void populateBrowseTable() {
    DefaultTableModel model = (DefaultTableModel) tblBrowse.getModel();
    model.setRowCount(0);

    // Get selected branch
    Object selected = cmbBranch.getSelectedItem();
    if (!(selected instanceof Branch)) {
        return; // no branch selected yet
    }

    Branch branch = (Branch) selected;

    // Check if this branch has a library
    if (branch.getLibrary() == null || branch.getLibrary().getBooks().isEmpty()) {
        return;
    }

    // Display all books in that branch
    for (Book book : branch.getLibrary().getBooks()) {
        Object[] row = new Object[5];
        row[0] = book.getSerialNumber();
        row[1] = book.getName();
        row[2] = (book.getAuthor() != null) ? book.getAuthor().getName() : "N/A";
        row[3] = branch.getName();
        row[4] = book.isRented() ? "Rented" : "Available";
        model.addRow(row);
    }
}


    private void onRentBook() {
    int selectedRow = tblBrowse.getSelectedRow();
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Please select a book to rent.", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
    }

    Branch selectedBranch = (Branch) cmbBranch.getSelectedItem();
    if (selectedBranch == null || selectedBranch.getLibrary() == null) return;

    Library library = selectedBranch.getLibrary();
    Book selectedBook = library.getBooks().get(selectedRow);

    if (selectedBook.isRented()) {
        JOptionPane.showMessageDialog(this, "This book is already rented.", "Not Available", JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (!(account.getPerson() instanceof Customer)) {
        JOptionPane.showMessageDialog(this, "Only customers can rent books.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Customer customer = (Customer) account.getPerson();
    system.rentBook(library, customer, selectedBook);

    JOptionPane.showMessageDialog(this, "Book rented successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    populateBrowseTable();
}

    private void onLogout() {
    if (container != null) {
        CardLayout layout = (CardLayout) container.getLayout();
        layout.show(container, "login");
    }
}

    private void setupBranchCombo() {
    DefaultComboBoxModel<Branch> branchModel = new DefaultComboBoxModel<>();

    if (system.getBranches() != null) {
        for (Branch b : system.getBranches()) {
            branchModel.addElement(b);
        }
    }

    cmbBranch.setModel((javax.swing.ComboBoxModel) branchModel); // safe cast


    // Make branch names readable
    cmbBranch.setRenderer(new javax.swing.DefaultListCellRenderer() {
        @Override
        public java.awt.Component getListCellRendererComponent(
                javax.swing.JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {

            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Branch) {
                Branch b = (Branch) value;
                setText(b.getName() + " (" + b.getCode() + ")");
            }
            return this;
        }
    });

    // Load table when a branch is selected
    cmbBranch.addActionListener(e -> populateBrowseTable());
}



    private void setupBrowseTab() {
    // Whenever user changes branch, refresh table
    cmbBranch.addActionListener(e -> refreshBookTable());

    // Rent button logic
    btnRent.addActionListener(e -> rentSelectedBook());

    // Populate on load
    refreshBookTable();
}

private void refreshBookTable() {
    DefaultTableModel model = (DefaultTableModel) tblBrowse.getModel();
    model.setRowCount(0);

    Object selected = cmbBranch.getSelectedItem();
    if (!(selected instanceof Branch)) return;

    Branch branch = (Branch) selected;
    if (branch.getLibrary() == null) return;

    for (Book b : branch.getLibrary().getBooks()) {
        model.addRow(new Object[]{
            b.getSerialNumber(),
            b.getName(),
            (b.getAuthor() != null ? b.getAuthor().getName() : "N/A"),
            branch.getName(),
            !b.isRented() ? "Available" : "Rented"
        });
    }
}

private void rentSelectedBook() {
    int selectedRow = tblBrowse.getSelectedRow();
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Please select a book to rent!");
        return;
    }

    Object selected = cmbBranch.getSelectedItem();
    if (!(selected instanceof Branch)) return;

    Branch branch = (Branch) selected;
    Book selectedBook = branch.getLibrary().getBooks().get(selectedRow);

    if (selectedBook.isRented()) {
        JOptionPane.showMessageDialog(this, "This book is already rented!");
        return;
    }

    // Proceed with renting
    Customer customer = (Customer) account.getPerson();
    RentalRecord record = new RentalRecord(selectedBook, customer);
    selectedBook.setRented(true);
    branch.getLibrary().getRentals().add(record);

    JOptionPane.showMessageDialog(this, "Book rented successfully!");
    refreshBookTable();
}

// =============================
// RETURN TAB CODE
// =============================

private void populateReturnTable() {
    DefaultTableModel model = (DefaultTableModel) tblReturn.getModel();
    model.setRowCount(0);

    if (!(account.getPerson() instanceof Customer)) return;
    Customer customer = (Customer) account.getPerson();

    // loop through all branches and libraries
    for (Branch branch : system.getBranches()) {
        Library lib = branch.getLibrary();
        if (lib == null || lib.getRentals() == null) continue;

        for (RentalRecord record : lib.getRentals()) {
            if (record.getCustomer() == customer && record.getStatus() == Model.RentalStatus.RENTED) {
                Object[] row = new Object[4];
                row[0] = record.getBook().getSerialNumber();
                row[1] = record.getBook().getName();
                row[2] = branch.getName();
                row[3] = record.getRentedOn();
                model.addRow(row);
            }
        }
    }
}

// When returning a book
private void onReturnSelected() {
    int selectedRow = tblReturn.getSelectedRow();
    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Select a book to return!");
        return;
    }

    int serial = (int) tblReturn.getValueAt(selectedRow, 0);
    String branchName = (String) tblReturn.getValueAt(selectedRow, 2);

    for (Branch branch : system.getBranches()) {
        if (branch.getName().equals(branchName)) {
            for (RentalRecord record : branch.getLibrary().getRentals()) {
                if (record.getBook().getSerialNumber() == serial && record.getStatus() == Model.RentalStatus.RENTED) {
                    record.markReturned();
                    record.getBook().setRented(false);
                    JOptionPane.showMessageDialog(this, "Book returned successfully!");
                    populateReturnTable();
                    return;
                }
            }
        }
    }
}

// Wire up buttons in constructor
private void setupReturnTab() {
    
    populateReturnTable();
    btnReturn.addActionListener(e -> onReturnSelected());
    btnReturnLogout.addActionListener(e -> onLogout());
}

// Populate the History tab with all rentals (past and current) for this customer
private void populateHistoryTable() {
    DefaultTableModel model = (DefaultTableModel) tblHistory.getModel();
    model.setRowCount(0);

    if (!(account.getPerson() instanceof Customer)) return;
    Customer customer = (Customer) account.getPerson();

    // Loop through all branches and collect all rentals for this customer
    for (Branch branch : system.getBranches()) {
        if (branch.getLibrary() == null) continue;

        for (RentalRecord r : branch.getLibrary().getRentals()) {
            if (r.getCustomer() == customer) {
                Object[] row = new Object[6];
                row[0] = r.getId();
                row[1] = r.getBook() != null ? r.getBook().getName() : "Unknown";
                row[2] = branch.getName();
                row[3] = r.getRentedOn() != null ? r.getRentedOn().toString() : "N/A";
                row[4] = r.getReturnedOn() != null ? r.getReturnedOn().toString() : "N/A";
                row[5] = r.getStatus() != null ? r.getStatus().toString() : "N/A";
                model.addRow(row);
            }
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

        tabsCustomer = new javax.swing.JTabbedPane();
        tabBrowse = new javax.swing.JPanel();
        lblBranch = new javax.swing.JLabel();
        cmbBranch = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBrowse = new javax.swing.JTable();
        btnBrowseLogout = new javax.swing.JButton();
        btnRent = new javax.swing.JButton();
        tabReturn = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblReturn = new javax.swing.JTable();
        btnReturnLogout = new javax.swing.JButton();
        btnReturn = new javax.swing.JButton();
        tabHistory = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblHistory = new javax.swing.JTable();
        btnHistoryLogout = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        lblBranch.setText("Branch:");

        cmbBranch.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Downtown", "Riverside", "Charles River" }));

        tblBrowse.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "SN", "Book", "Author", "Branch", "Available"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblBrowse);
        if (tblBrowse.getColumnModel().getColumnCount() > 0) {
            tblBrowse.getColumnModel().getColumn(0).setResizable(false);
            tblBrowse.getColumnModel().getColumn(1).setResizable(false);
            tblBrowse.getColumnModel().getColumn(2).setResizable(false);
            tblBrowse.getColumnModel().getColumn(3).setResizable(false);
            tblBrowse.getColumnModel().getColumn(4).setResizable(false);
        }

        btnBrowseLogout.setText("Logout");

        btnRent.setText("Rent Book");

        javax.swing.GroupLayout tabBrowseLayout = new javax.swing.GroupLayout(tabBrowse);
        tabBrowse.setLayout(tabBrowseLayout);
        tabBrowseLayout.setHorizontalGroup(
            tabBrowseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tabBrowseLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tabBrowseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnRent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tabBrowseLayout.createSequentialGroup()
                        .addComponent(lblBranch)
                        .addGap(18, 18, 18)
                        .addComponent(cmbBranch, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 849, Short.MAX_VALUE)
                    .addComponent(btnBrowseLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        tabBrowseLayout.setVerticalGroup(
            tabBrowseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabBrowseLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(tabBrowseLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBranch)
                    .addComponent(cmbBranch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRent)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBrowseLogout)
                .addContainerGap())
        );

        tabsCustomer.addTab("Browse", tabBrowse);

        tblReturn.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "SN", "Book", "Branch", "Rented Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblReturn);
        if (tblReturn.getColumnModel().getColumnCount() > 0) {
            tblReturn.getColumnModel().getColumn(0).setResizable(false);
            tblReturn.getColumnModel().getColumn(1).setResizable(false);
            tblReturn.getColumnModel().getColumn(2).setResizable(false);
            tblReturn.getColumnModel().getColumn(3).setResizable(false);
        }

        btnReturnLogout.setText("Logout");

        btnReturn.setText("Return Selected");

        javax.swing.GroupLayout tabReturnLayout = new javax.swing.GroupLayout(tabReturn);
        tabReturn.setLayout(tabReturnLayout);
        tabReturnLayout.setHorizontalGroup(
            tabReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tabReturnLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tabReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnReturnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 849, Short.MAX_VALUE)
                    .addComponent(btnReturn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        tabReturnLayout.setVerticalGroup(
            tabReturnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabReturnLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 461, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReturn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReturnLogout)
                .addContainerGap())
        );

        tabsCustomer.addTab("Return", tabReturn);

        tblHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Book", "Branch", "Rented", "Returned", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblHistory);
        if (tblHistory.getColumnModel().getColumnCount() > 0) {
            tblHistory.getColumnModel().getColumn(0).setResizable(false);
            tblHistory.getColumnModel().getColumn(1).setResizable(false);
            tblHistory.getColumnModel().getColumn(2).setResizable(false);
            tblHistory.getColumnModel().getColumn(3).setResizable(false);
            tblHistory.getColumnModel().getColumn(4).setResizable(false);
            tblHistory.getColumnModel().getColumn(5).setResizable(false);
        }

        btnHistoryLogout.setText("Logout");

        javax.swing.GroupLayout tabHistoryLayout = new javax.swing.GroupLayout(tabHistory);
        tabHistory.setLayout(tabHistoryLayout);
        tabHistoryLayout.setHorizontalGroup(
            tabHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabHistoryLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tabHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnHistoryLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 849, Short.MAX_VALUE))
                .addContainerGap())
        );
        tabHistoryLayout.setVerticalGroup(
            tabHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabHistoryLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 490, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnHistoryLogout)
                .addContainerGap())
        );

        tabsCustomer.addTab("History", tabHistory);

        add(tabsCustomer, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBrowseLogout;
    private javax.swing.JButton btnHistoryLogout;
    private javax.swing.JButton btnRent;
    private javax.swing.JButton btnReturn;
    private javax.swing.JButton btnReturnLogout;
    private javax.swing.JComboBox<String> cmbBranch;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblBranch;
    private javax.swing.JPanel tabBrowse;
    private javax.swing.JPanel tabHistory;
    private javax.swing.JPanel tabReturn;
    private javax.swing.JTabbedPane tabsCustomer;
    private javax.swing.JTable tblBrowse;
    private javax.swing.JTable tblHistory;
    private javax.swing.JTable tblReturn;
    // End of variables declaration//GEN-END:variables
}
