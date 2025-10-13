/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package UI.admin;

import Model.Branch;
import Model.BranchManagerRole;
import Model.Customer;
import Model.CustomerRole;
import Model.Employee;
import Model.LibrarySystem;
import Model.UserAccount;
import java.awt.CardLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;


/**
 *
 * @author rithwikvarma
 */
public class AdminWorkAreaJPanel extends javax.swing.JPanel {

    private JPanel container;
    private LibrarySystem system;
    private UserAccount account;
    
    /**
     * Creates new form AdminWorkAreaJPanel
     */
    
    public AdminWorkAreaJPanel() {
        initComponents();
        // Ensure tabs live in the CENTER of BorderLayout
        setLayout(new java.awt.BorderLayout());
        remove(tabsAdmin);
        add(tabsAdmin, java.awt.BorderLayout.CENTER);
    }
    
    private void setupBranchesTable() {
    DefaultTableModel m = new DefaultTableModel(
            new Object[]{"ID", "Name", "Building No", "Manager"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    tblBranches.setModel(m);
    tblBranches.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
}

private void refreshBranches() {
    DefaultTableModel m = (DefaultTableModel) tblBranches.getModel();
    m.setRowCount(0);
    for (Branch b : system.getBranches()) {
        String building = (b.getLibrary() != null) ? b.getLibrary().getBuildingNo() : "-";
        String manager  = (b.getBranchManager() != null)
                ? b.getBranchManager().getName() + " (Emp#" + b.getBranchManager().getEmployeeId() + ")"
                : "-";
        m.addRow(new Object[]{ b.getId(), b.getName(), building, manager });
    }
}

private void hookBranchButtons() {
    btnCreateBranch.addActionListener(e -> onCreateBranch());
    btnDeleteBranch.addActionListener(e -> onDeleteBranch());
    btnLogoutAdmin.addActionListener(e -> onLogout());
}

private void onCreateBranch() {
    String name = txtName.getText().trim();
    String building = txtBuildingNo.getText().trim();
    String mgrName = txtBranchManager.getText().trim();

    if (name.isEmpty() || building.isEmpty() || mgrName.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill Name, Building No, and Manager.");
        return;
    }

    // simple manager for now (Employees tab can set experience properly later)
    Employee mgr = new Employee(mgrName, 1);
    system.addBranch(name, building, mgr);

    txtName.setText("");
    txtBuildingNo.setText("");
    txtBranchManager.setText("");
    refreshBranches();
}

private void onDeleteBranch() {
    int row = tblBranches.getSelectedRow();
    if (row < 0) { JOptionPane.showMessageDialog(this, "Select a branch to delete."); return; }

    int id = (int) tblBranches.getValueAt(row, 0);
    int confirm = JOptionPane.showConfirmDialog(
            this, "Delete selected branch? (This is the only DELETE allowed)",
            "Confirm", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    system.getBranches().removeIf(b -> b.getId() == id);
    refreshBranches();
}

private void onLogout() {
if (container != null) {
((CardLayout) container.getLayout()).show(container, "login");
}
}

// ---- EMPLOYEES TAB ----

// Fill the Branch combo with the current branches
private void setupEmployeesTab() {
    DefaultComboBoxModel<Branch> Model = new DefaultComboBoxModel<>();
    for (Branch b : system.getBranches()) {
        Model.addElement(b);
    }
    cmbEmpBranch.setModel(Model);

    // Optional: make the combo render nicely as "Boston (Branch #1)"
    cmbEmpBranch.setRenderer(new javax.swing.DefaultListCellRenderer() {
        @Override
        public java.awt.Component getListCellRendererComponent(
                javax.swing.JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Branch b) {
                setText(b.getName() + " (Branch #" + b.getId() + ")");
            }
            return this;
        }
    });
}

// Wire the Assign + Logout buttons
private void hookEmployeesButtons() {
    btnAssignManager.addActionListener(e -> onAssignManager());
    btnLogout.addActionListener(e -> onLogoutFromEmployees());
}

// Create Employee + UserAccount + assign as Branch Manager
private void onAssignManager() {
    Branch selected = (Branch) cmbEmpBranch.getSelectedItem();
    String name = txtEmpName.getText().trim();
    String expText = txtExperience.getText().trim();
    String username = txtUsername.getText().trim();
    String password = txtPassword.getText().trim();

    if (selected == null) {
        JOptionPane.showMessageDialog(this, "Please choose a Branch.");
        return;
    }
    if (name.isEmpty() || expText.isEmpty() || username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill Name, Experience, Username and Password.");
        return;
    }

    int years;
    try {
        years = Integer.parseInt(expText);
        if (years < 0) throw new NumberFormatException();
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Experience must be a non-negative whole number.");
        return;
    }

    // Create the manager (Employee)
    Employee mgr = new Employee(name, years);

    // Create a Branch Manager user account linked to that Employee
    system.getUserAccounts().createUserAccount(username, password, new BranchManagerRole(), mgr);

    // Assign this employee as the branch's manager
    selected.setBranchManager(mgr);

    // Small confirmation + clear inputs
    JOptionPane.showMessageDialog(this, "Assigned " + name + " as manager of " + selected.getName()
            + " and created login: " + username);

    txtEmpName.setText("");
    txtExperience.setText("");
    txtUsername.setText("");
    txtPassword.setText("");

    // If you show the manager in the Branches tab table, refresh it:
    refreshBranches();
}

// Just bounce back to login card (same as other logout)
private void onLogoutFromEmployees() {
java.awt.CardLayout cl = (java.awt.CardLayout) container.getLayout();
cl.show(container, "login");
}


// ---------- CUSTOMERS TAB ----------

private void hookCustomersTab() {
    // register button
    btnRegisterCust.addActionListener(e -> onRegisterCustomer());
    // optional separate logout button on this tab
    if (btnCustLogout != null) {
        btnCustLogout.addActionListener(e -> onLogout());
    }
}

private void onRegisterCustomer() {
    String name = txtCustName.getText().trim();
    String username = txtCustUsername.getText().trim();

    // txtCustPassword might be a JPasswordField or a JTextField depending on how you added it
    String password;
    try {
        // works if it's JPasswordField
        password = new String(((javax.swing.JPasswordField) txtCustPassword).getPassword());
    } catch (ClassCastException ex) {
        // fallback if it's JTextField
        password = txtCustPassword.getText().trim();
    }

    if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill Name, Username and Password.");
        return;
    }

    // create the Customer person
    Customer c = new Customer(name);

    // create a user account with CustomerRole
    system.getUserAccounts().createUserAccount(username, password, new CustomerRole(), c);

    JOptionPane.showMessageDialog(this, "Customer registered and account created for: " + name);

    // clear fields
    txtCustName.setText("");
    txtCustUsername.setText("");
    if (txtCustPassword instanceof javax.swing.JPasswordField jp) {
        jp.setText("");
    } else {
        txtCustPassword.setText("");
    }

    // update Users table so it shows the new account
    refreshUsersTable();
}

// ---------- USERS TAB ----------

private void setupUsersTabModel() {
    if (tblUser == null) return;

    tblUser.setModel(new javax.swing.table.DefaultTableModel(
        new Object[][] {},
        new String[] {"Username", "Role"}
    ) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    });

    tblUser.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
}

private void refreshUsersTable() {
    if (tblUser == null) return;

    var model = (javax.swing.table.DefaultTableModel) tblUser.getModel();
    model.setRowCount(0);

    for (Model.UserAccount ua : system.getUserAccounts().getUserAccounts()) {
        model.addRow(new Object[]{
            ua.getUsername(),
            ua.getRole().getType()
        });
    }
}

private void hookUsersTab() {
    if (btnUserLogout != null) {
        btnUserLogout.addActionListener(e -> onLogout());
    }
}




    
    public AdminWorkAreaJPanel(JPanel container, LibrarySystem system, UserAccount account) {
        this();
        this.container = container;
        this.system = system;
        this.account = account;
        

        setupBranchesTable();
        hookBranchButtons();
        refreshBranches();
        
        setupEmployeesTab();
        hookEmployeesButtons();
        
        setupUsersTabModel();
        hookCustomersTab();
        refreshUsersTable();
        
        tabsAdmin.addChangeListener(e -> {
        if (tabsAdmin.getSelectedComponent() == tabUsers) {
        refreshUsersTable();
    }
});
    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabsAdmin = new javax.swing.JTabbedPane();
        tabBranches = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblBuildingNo = new javax.swing.JLabel();
        txtBuildingNo = new javax.swing.JTextField();
        btnCreateBranch = new javax.swing.JButton();
        lblBranchManager = new javax.swing.JLabel();
        txtBranchManager = new javax.swing.JTextField();
        ScrollPane = new javax.swing.JScrollPane();
        tblBranches = new javax.swing.JTable();
        btnDeleteBranch = new javax.swing.JButton();
        btnLogoutAdmin = new javax.swing.JButton();
        tabEmployees = new javax.swing.JPanel();
        lblBranch = new javax.swing.JLabel();
        lblEmpName = new javax.swing.JLabel();
        lblExperience = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        lblPassword = new javax.swing.JLabel();
        cmbEmpBranch = new javax.swing.JComboBox();
        txtEmpName = new javax.swing.JTextField();
        txtExperience = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        txtPassword = new javax.swing.JTextField();
        btnAssignManager = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        tabCustomers = new javax.swing.JPanel();
        lblCustName = new javax.swing.JLabel();
        txtCustName = new javax.swing.JTextField();
        lblCustUsername = new javax.swing.JLabel();
        txtCustUsername = new javax.swing.JTextField();
        lblCustPassword = new javax.swing.JLabel();
        txtCustPassword = new javax.swing.JTextField();
        btnCustLogout = new javax.swing.JButton();
        btnRegisterCust = new javax.swing.JButton();
        tabUsers = new javax.swing.JPanel();
        PaneScroll = new javax.swing.JScrollPane();
        tblUser = new javax.swing.JTable();
        btnUserLogout = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        lblName.setText("Name:");

        txtName.setColumns(18);

        lblBuildingNo.setText("Building No:");

        txtBuildingNo.setColumns(18);

        btnCreateBranch.setText("Create Branch");

        lblBranchManager.setText("Manager");

        tblBranches.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Bulding No", "Manager"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScrollPane.setViewportView(tblBranches);
        if (tblBranches.getColumnModel().getColumnCount() > 0) {
            tblBranches.getColumnModel().getColumn(0).setResizable(false);
            tblBranches.getColumnModel().getColumn(1).setResizable(false);
            tblBranches.getColumnModel().getColumn(2).setResizable(false);
            tblBranches.getColumnModel().getColumn(3).setResizable(false);
        }

        btnDeleteBranch.setText("Delete Selected");

        btnLogoutAdmin.setText("Logout");

        javax.swing.GroupLayout tabBranchesLayout = new javax.swing.GroupLayout(tabBranches);
        tabBranches.setLayout(tabBranchesLayout);
        tabBranchesLayout.setHorizontalGroup(
            tabBranchesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabBranchesLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblName)
                .addGap(18, 18, 18)
                .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(lblBuildingNo)
                .addGap(18, 18, 18)
                .addComponent(txtBuildingNo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblBranchManager)
                .addGap(18, 18, 18)
                .addComponent(txtBranchManager, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(btnCreateBranch, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tabBranchesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ScrollPane)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tabBranchesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnDeleteBranch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tabBranchesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnLogoutAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        tabBranchesLayout.setVerticalGroup(
            tabBranchesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabBranchesLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(tabBranchesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblName)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBuildingNo)
                    .addComponent(txtBuildingNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCreateBranch)
                    .addComponent(lblBranchManager)
                    .addComponent(txtBranchManager, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(btnDeleteBranch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLogoutAdmin)
                .addContainerGap(94, Short.MAX_VALUE))
        );

        tabsAdmin.addTab("Branches", tabBranches);

        lblBranch.setText("Branch");

        lblEmpName.setText("Name");

        lblExperience.setText("Experience");

        lblUsername.setText("Username");

        lblPassword.setText("Password");

        cmbEmpBranch.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnAssignManager.setText("Assign Manager + Account");

        btnLogout.setText("Logout");

        javax.swing.GroupLayout tabEmployeesLayout = new javax.swing.GroupLayout(tabEmployees);
        tabEmployees.setLayout(tabEmployeesLayout);
        tabEmployeesLayout.setHorizontalGroup(
            tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabEmployeesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAssignManager, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(tabEmployeesLayout.createSequentialGroup()
                        .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPassword)
                            .addComponent(lblUsername)
                            .addComponent(lblExperience)
                            .addComponent(lblEmpName)
                            .addComponent(lblBranch))
                        .addGap(344, 344, 344)
                        .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbEmpBranch, 0, 420, Short.MAX_VALUE)
                            .addComponent(txtEmpName)
                            .addComponent(txtExperience)
                            .addComponent(txtUsername)
                            .addComponent(txtPassword))
                        .addGap(0, 24, Short.MAX_VALUE))
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        tabEmployeesLayout.setVerticalGroup(
            tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabEmployeesLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBranch)
                    .addComponent(cmbEmpBranch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEmpName)
                    .addComponent(txtEmpName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblExperience)
                    .addComponent(txtExperience, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsername)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(tabEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 294, Short.MAX_VALUE)
                .addComponent(btnAssignManager)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLogout)
                .addGap(62, 62, 62))
        );

        tabsAdmin.addTab("Employeers", tabEmployees);

        lblCustName.setText("Name:");

        lblCustUsername.setText("Username:");

        lblCustPassword.setText("Password:");

        btnCustLogout.setText("Logout");

        btnRegisterCust.setText("Register Customer");

        javax.swing.GroupLayout tabCustomersLayout = new javax.swing.GroupLayout(tabCustomers);
        tabCustomers.setLayout(tabCustomersLayout);
        tabCustomersLayout.setHorizontalGroup(
            tabCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabCustomersLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblCustName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtCustName, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(lblCustUsername)
                .addGap(18, 18, 18)
                .addComponent(txtCustUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(lblCustPassword)
                .addGap(18, 18, 18)
                .addComponent(txtCustPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
            .addGroup(tabCustomersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tabCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCustLogout, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRegisterCust, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        tabCustomersLayout.setVerticalGroup(
            tabCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabCustomersLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(tabCustomersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCustName)
                    .addComponent(txtCustName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCustUsername)
                    .addComponent(txtCustUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCustPassword)
                    .addComponent(txtCustPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 510, Short.MAX_VALUE)
                .addComponent(btnRegisterCust)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCustLogout)
                .addContainerGap())
        );

        tabsAdmin.addTab("Customers", tabCustomers);

        tblUser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Username", "Role"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        PaneScroll.setViewportView(tblUser);
        if (tblUser.getColumnModel().getColumnCount() > 0) {
            tblUser.getColumnModel().getColumn(0).setResizable(false);
            tblUser.getColumnModel().getColumn(1).setResizable(false);
        }

        btnUserLogout.setText("Logout");
        btnUserLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUserLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tabUsersLayout = new javax.swing.GroupLayout(tabUsers);
        tabUsers.setLayout(tabUsersLayout);
        tabUsersLayout.setHorizontalGroup(
            tabUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabUsersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tabUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PaneScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 853, Short.MAX_VALUE)
                    .addComponent(btnUserLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        tabUsersLayout.setVerticalGroup(
            tabUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabUsersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PaneScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnUserLogout)
                .addGap(33, 33, 33))
        );

        tabsAdmin.addTab("Users", tabUsers);

        add(tabsAdmin, java.awt.BorderLayout.PAGE_START);
    }// </editor-fold>//GEN-END:initComponents

    private void btnUserLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserLogoutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUserLogoutActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane PaneScroll;
    private javax.swing.JScrollPane ScrollPane;
    private javax.swing.JButton btnAssignManager;
    private javax.swing.JButton btnCreateBranch;
    private javax.swing.JButton btnCustLogout;
    private javax.swing.JButton btnDeleteBranch;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnLogoutAdmin;
    private javax.swing.JButton btnRegisterCust;
    private javax.swing.JButton btnUserLogout;
    private javax.swing.JComboBox cmbEmpBranch;
    private javax.swing.JLabel lblBranch;
    private javax.swing.JLabel lblBranchManager;
    private javax.swing.JLabel lblBuildingNo;
    private javax.swing.JLabel lblCustName;
    private javax.swing.JLabel lblCustPassword;
    private javax.swing.JLabel lblCustUsername;
    private javax.swing.JLabel lblEmpName;
    private javax.swing.JLabel lblExperience;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel tabBranches;
    private javax.swing.JPanel tabCustomers;
    private javax.swing.JPanel tabEmployees;
    private javax.swing.JPanel tabUsers;
    private javax.swing.JTabbedPane tabsAdmin;
    private javax.swing.JTable tblBranches;
    private javax.swing.JTable tblUser;
    private javax.swing.JTextField txtBranchManager;
    private javax.swing.JTextField txtBuildingNo;
    private javax.swing.JTextField txtCustName;
    private javax.swing.JTextField txtCustPassword;
    private javax.swing.JTextField txtCustUsername;
    private javax.swing.JTextField txtEmpName;
    private javax.swing.JTextField txtExperience;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
