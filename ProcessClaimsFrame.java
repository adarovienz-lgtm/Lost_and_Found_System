/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package lostandfoundsystem.gui;

/**
 *
 * @author vienzadaro
 */


import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
public class ProcessClaimsFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProcessClaimsFrame.class.getName());

    public ProcessClaimsFrame() {
        initComponents();
        applyCustomDesign();
        populateComboBoxes();
        refreshClaimsTable();
        txtClaimDate.setText(LocalDate.now().toString());
        setLocationRelativeTo(null);
    }

    private void applyCustomDesign() {
        java.awt.Color bgColor = new java.awt.Color(236, 240, 241);
        java.awt.Color darkSlate = new java.awt.Color(44, 62, 80);
        java.awt.Color successGreen = new java.awt.Color(39, 174, 96);
        java.awt.Color warningOrange = new java.awt.Color(211, 84, 0);

        this.getContentPane().removeAll();
        this.getContentPane().setBackground(bgColor);
        this.getContentPane().setLayout(new java.awt.BorderLayout(15, 15));

        javax.swing.JLabel titleLabel = new javax.swing.JLabel("🏷️ PROCESS ITEM CLAIMS");
        titleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        titleLabel.setForeground(darkSlate);
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        styleButton(btnProcessClaim, "✅ Process Claim", successGreen, java.awt.Color.WHITE);
        styleButton(btnClear, "🧹 Clear Form", warningOrange, java.awt.Color.WHITE);
        styleButton(btnSearch, "🔍 Search", darkSlate, java.awt.Color.WHITE);
        styleButton(btnBack, "🔙 Back", darkSlate, java.awt.Color.WHITE);
        
        java.awt.Font labelFont = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13);
        jLabel1.setText("Select Item:");     jLabel1.setFont(labelFont); jLabel1.setForeground(darkSlate);
        jLabel2.setText("Claimant Name:");   jLabel2.setFont(labelFont); jLabel2.setForeground(darkSlate);
        jLabel3.setText("Date Processed:");   jLabel3.setFont(labelFont); jLabel3.setForeground(darkSlate);
        jLabel4.setText("Verify Notes:");     jLabel4.setFont(labelFont); jLabel4.setForeground(darkSlate);

        txtClaimDate.setEditable(false); 
        
        tblClaims.setRowHeight(25);
        tblClaims.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        tblClaims.getTableHeader().setBackground(darkSlate);
        tblClaims.getTableHeader().setForeground(java.awt.Color.WHITE);
        
        javax.swing.JPanel topPanel = new javax.swing.JPanel(new java.awt.BorderLayout());
        topPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 20, 10, 20));
        topPanel.setBackground(bgColor);
        
        javax.swing.JPanel searchBox = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        searchBox.setOpaque(false);
        javax.swing.JLabel searchLabel = new javax.swing.JLabel("Search Claims: ");
        searchLabel.setFont(labelFont);
        searchLabel.setForeground(darkSlate);
        searchBox.add(searchLabel);
        searchBox.add(txtSearch);
        searchBox.add(btnSearch);
        
        topPanel.add(btnBack, java.awt.BorderLayout.WEST);
        topPanel.add(titleLabel, java.awt.BorderLayout.CENTER);
        topPanel.add(searchBox, java.awt.BorderLayout.EAST);
        
        this.getContentPane().add(topPanel, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel formPanel = new javax.swing.JPanel(new java.awt.GridBagLayout());
        formPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createEmptyBorder(10, 20, 20, 10),
            javax.swing.BorderFactory.createTitledBorder(null, "Claim Entry Details", 
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
                javax.swing.border.TitledBorder.DEFAULT_POSITION, labelFont, darkSlate)
        ));
        formPanel.setBackground(bgColor);
        java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
        gbc.insets = new java.awt.Insets(15, 10, 15, 10);
        gbc.fill = java.awt.GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0; formPanel.add(jLabel1, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; formPanel.add(cmbItems, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; formPanel.add(jLabel2, gbc);
        gbc.gridx = 1; formPanel.add(cmbClaimants, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(jLabel3, gbc);
        gbc.gridx = 1; formPanel.add(txtClaimDate, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(jLabel4, gbc);
        gbc.gridx = 1; formPanel.add(txtNotes, gbc);

        javax.swing.JPanel btnPanel = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 10, 10));
        btnPanel.setOpaque(false);
        btnPanel.add(btnProcessClaim);
        btnPanel.add(btnClear);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.insets = new java.awt.Insets(25, 10, 10, 10);
        formPanel.add(btnPanel, gbc);

        gbc.gridy = 5; gbc.weighty = 1.0;
        formPanel.add(new javax.swing.JLabel(""), gbc);

        formPanel.setPreferredSize(new java.awt.Dimension(360, 0));
        this.getContentPane().add(formPanel, java.awt.BorderLayout.WEST);

        javax.swing.JPanel tablePanel = new javax.swing.JPanel(new java.awt.BorderLayout());
        tablePanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 20, 20));
        tablePanel.setOpaque(false);
        tablePanel.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        
        this.getContentPane().add(tablePanel, java.awt.BorderLayout.CENTER);

        this.revalidate();
        this.repaint();
    }
    
    private void styleButton(javax.swing.JButton btn, String text, java.awt.Color bg, java.awt.Color fg) {
        btn.setText(text);
        btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblClaims = new javax.swing.JTable();
        cmbItems = new javax.swing.JComboBox<>();
        cmbClaimants = new javax.swing.JComboBox<>();
        txtClaimDate = new javax.swing.JTextField();
        txtNotes = new javax.swing.JTextField();
        btnBack = new javax.swing.JButton();
        btnProcessClaim = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblClaims.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Claim ID", "Item Name", "Claimed By", "Date Processed", "Verification Notes"
            }
        ));
        jScrollPane1.setViewportView(tblClaims);

        cmbItems.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbItems.addActionListener(this::cmbItemsActionPerformed);

        cmbClaimants.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        btnProcessClaim.setText("Claim");
        btnProcessClaim.addActionListener(this::btnProcessClaimActionPerformed);

        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);

        jLabel1.setText("Items:");

        jLabel2.setText("Claimants:");

        jLabel3.setText("Date:");

        jLabel4.setText("Notes:");

        txtSearch.addActionListener(this::txtSearchActionPerformed);

        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(btnBack))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnClear)
                            .addComponent(btnProcessClaim)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtClaimDate)
                            .addComponent(cmbClaimants, 0, 142, Short.MAX_VALUE)
                            .addComponent(cmbItems, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNotes))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSearch)
                        .addGap(89, 89, 89))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 711, Short.MAX_VALUE)
                        .addGap(55, 55, 55))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(96, 96, 96)
                .addComponent(btnBack)
                .addGap(92, 92, 92)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbItems, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbClaimants, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtClaimDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNotes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addComponent(btnProcessClaim)
                .addGap(32, 32, 32)
                .addComponent(btnClear)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(56, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addGap(28, 28, 28)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 498, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnProcessClaimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProcessClaimActionPerformed

    if (cmbItems.getSelectedItem() == null || cmbClaimants.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(this, "Please select both an Item and a Claimant.", "Input Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    ComboItem selectedItem = (ComboItem) ((javax.swing.JComboBox) cmbItems).getSelectedItem();
    ComboItem selectedClaimant = (ComboItem) ((javax.swing.JComboBox) cmbClaimants).getSelectedItem();
    String notes = txtNotes.getText();
    String date = txtClaimDate.getText();

    try {
        java.sql.Connection conn = lostandfoundsystem.DBConnection.getConnection();
        conn.setAutoCommit(false); 

        String insertSql = "INSERT INTO claims (item_id, claimant_id, claim_date, verification_notes) VALUES (?, ?, ?, ?)";
        java.sql.PreparedStatement pstInsert = conn.prepareStatement(insertSql);
        pstInsert.setInt(1, selectedItem.getId());
        pstInsert.setInt(2, selectedClaimant.getId());
        pstInsert.setString(3, date);
        pstInsert.setString(4, notes);
        pstInsert.executeUpdate();

        String updateSql = "UPDATE items SET status = 'Claimed' WHERE item_id = ?";
        java.sql.PreparedStatement pstUpdate = conn.prepareStatement(updateSql);
        pstUpdate.setInt(1, selectedItem.getId());
        pstUpdate.executeUpdate();

        conn.commit();
        JOptionPane.showMessageDialog(this, "Claim processed successfully!");

        txtNotes.setText("");
        populateComboBoxes();
        refreshClaimsTable();

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error processing claim: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        ex.printStackTrace();
    }   // TODO add your handling code here:
    }//GEN-LAST:event_btnProcessClaimActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed

        txtNotes.setText("");
        if (cmbItems.getItemCount() > 0) cmbItems.setSelectedIndex(0);
        if (cmbClaimants.getItemCount() > 0) cmbClaimants.setSelectedIndex(0);

        txtSearch.setText("");

        refreshClaimsTable();      // TODO add your handling code here:
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
new DashboardFrame().setVisible(true);
this.dispose();       // TODO add your handling code here:
    }//GEN-LAST:event_btnBackActionPerformed

    private void cmbItemsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbItemsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbItemsActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
     String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            refreshClaimsTable(); 
            return;
        }
        
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblClaims.getModel();
        model.setRowCount(0);
        
        try {
            java.sql.Connection conn = lostandfoundsystem.DBConnection.getConnection();

            String sql = "SELECT c.claim_id, i.item_name, cl.full_name, c.claim_date, c.verification_notes " +
                         "FROM claims c " +
                         "JOIN items i ON c.item_id = i.item_id " +
                         "JOIN claimants cl ON c.claimant_id = cl.claimant_id " +
                         "WHERE i.item_name LIKE ? OR cl.full_name LIKE ? OR cl.student_id LIKE ?";
                         
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            String wildCardPattern = "%" + keyword + "%";

            pst.setString(1, wildCardPattern); 
            pst.setString(2, wildCardPattern); 
            pst.setString(3, wildCardPattern); 
            
            java.sql.ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("claim_id"),
                    rs.getString("item_name"),
                    rs.getString("full_name"),
                    rs.getDate("claim_date"),
                    rs.getString("verification_notes")
                });
            }
            
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Search failed: " + ex.getMessage());
            ex.printStackTrace();
        }   // TODO add your handling code here:
        
    }//GEN-LAST:event_btnSearchActionPerformed

    /** 
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new ProcessClaimsFrame().setVisible(true));
    }

    private static class ComboItem {
        private final int id;
        private final String value;

        public ComboItem(int id, String value) {
            this.id = id;
            this.value = value;
        }

        public int getId() { return id; }
        @Override
        public String toString() { return value; }  
    }   

    public void populateComboBoxes() {
        cmbItems.removeAllItems();
        cmbClaimants.removeAllItems();

        try {
            java.sql.Connection conn = lostandfoundsystem.DBConnection.getConnection();
            
            String itemSql = "SELECT item_id, item_name FROM items WHERE status = 'Available'";    
            java.sql.PreparedStatement pstItem = conn.prepareStatement(itemSql);
            java.sql.ResultSet rsItem = pstItem.executeQuery();
            javax.swing.JComboBox rawItems = cmbItems;
            while (rsItem.next()) {
                rawItems.addItem(new ComboItem(rsItem.getInt("item_id"), rsItem.getString("item_name")));
            }

            String claimantSql = "SELECT claimant_id, full_name, student_id FROM claimants";
            java.sql.PreparedStatement pstClaimant = conn.prepareStatement(claimantSql);
            java.sql.ResultSet rsClaimant = pstClaimant.executeQuery();
            javax.swing.JComboBox rawClaimants = cmbClaimants;
            while (rsClaimant.next()) {
                String label = rsClaimant.getString("full_name") + " (" + rsClaimant.getString("student_id") + ")";
                rawClaimants.addItem(new ComboItem(rsClaimant.getInt("claimant_id"), label));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void refreshClaimsTable() {
        DefaultTableModel model = (DefaultTableModel) tblClaims.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = lostandfoundsystem.DBConnection.getConnection();
            String sql = "SELECT c.claim_id, i.item_name, cl.full_name, c.claim_date, c.verification_notes " +
                         "FROM claims c " +
                         "JOIN items i ON c.item_id = i.item_id " +
                         "JOIN claimants cl ON c.claimant_id = cl.claimant_id";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            java.sql.ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("claim_id"),
                    rs.getString("item_name"),
                    rs.getString("full_name"),
                    rs.getDate("claim_date"),
                    rs.getString("verification_notes")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnProcessClaim;
    private javax.swing.JButton btnSearch;
    private javax.swing.JComboBox<String> cmbClaimants;
    private javax.swing.JComboBox<String> cmbItems;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblClaims;
    private javax.swing.JTextField txtClaimDate;
    private javax.swing.JTextField txtNotes;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
