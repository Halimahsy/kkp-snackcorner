/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package kkp;
import java.sql.*;
import javax.swing.ImageIcon;
import koneksi.koneksi;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author spin
 */
public class invoice extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(invoice.class.getName());

    /**
     * Creates new form invouce
     */
    public invoice() {
        initComponents();
        loadTable();
        
         jLabel8.setIcon(new ImageIcon(getClass().getResource("/images/bgpolos.png")));
          jLabel9.setIcon(new ImageIcon(getClass().getResource("/images/bgpolos.png")));
           jLabel10.setIcon(new ImageIcon(getClass().getResource("/images/bgpolos.png")));
    }
    


    private void loadTable() {
        DefaultTableModel model = new DefaultTableModel();

model.addColumn("ID Product");   // Hidden
model.addColumn("Product");
model.addColumn("Price");
model.addColumn("Qty");
model.addColumn("Subtotal");

tableinvoice.setModel(model);

// Hide ID Product
tableinvoice.getColumnModel().getColumn(0).setMinWidth(0);
tableinvoice.getColumnModel().getColumn(0).setMaxWidth(0);
tableinvoice.getColumnModel().getColumn(0).setPreferredWidth(0);
    }
    
private int getGrandTotal() {

    DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

    int grandTotal = 0;

    for (int i = 0; i < model.getRowCount(); i++) {
        grandTotal += Integer.parseInt(model.getValueAt(i, 4).toString()); // Column 4 = Subtotal
    }

    return grandTotal;
}

private int getTotalQty() {

    DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

    int qty = 0;

    for (int i = 0; i < model.getRowCount(); i++) {
        qty += Integer.parseInt(model.getValueAt(i, 3).toString());
    }

    return qty;
}

private int saveInvoice() {

    try {

        Connection conn = koneksi.getConnection();

        String sql = "INSERT INTO invoice (total_qty, grand_total, invoice_date) "
                   + "VALUES (?, ?, NOW())";

        PreparedStatement pst = conn.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS);

        pst.setInt(1, getTotalQty());
        pst.setInt(2, getGrandTotal());

        pst.executeUpdate();

        ResultSet rs = pst.getGeneratedKeys();

        if (rs.next()) {
            return rs.getInt(1);
        }

        pst.close();

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
    }

    return -1;
}
private void saveInvoiceDetail(int idInvoice){
try {

    Connection conn = koneksi.getConnection();

    DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

    String sql = "INSERT INTO invoice_detail "
               + "(id_invoice, id_product, price, qty, subtotal) "
               + "VALUES (?,?,?,?,?)";

    PreparedStatement pst = conn.prepareStatement(sql);

    for (int i = 0; i < model.getRowCount(); i++) {

        pst.setInt(1, idInvoice);   // Invoice ID

        pst.setString(2, model.getValueAt(i, 0).toString()); // id_product

        pst.setInt(3,
                Integer.parseInt(model.getValueAt(i, 2).toString())); // price

        pst.setInt(4,
                Integer.parseInt(model.getValueAt(i, 3).toString())); // qty

        pst.setInt(5,
                Integer.parseInt(model.getValueAt(i, 4).toString())); // subtotal

        pst.executeUpdate();
    }

    pst.close();

    javax.swing.JOptionPane.showMessageDialog(this, "Invoice Detail Saved!");

} catch (Exception e) {
    javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
}
}

private void updateInventory() {

    System.out.println("updateInventory() called");

    try {

        Connection conn = koneksi.getConnection();

        DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

        for (int i = 0; i < model.getRowCount(); i++) {

            String idProduct = model.getValueAt(i, 0).toString();
            int qtySold = Integer.parseInt(model.getValueAt(i, 3).toString());

            // Get all ingredients for this product
            String sqlRecipe = "SELECT id_item, qty FROM recipe_detail WHERE id_product=?";

            PreparedStatement pstRecipe = conn.prepareStatement(sqlRecipe);
            pstRecipe.setString(1, idProduct);

            ResultSet rs = pstRecipe.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                String idItem = rs.getString("id_item");
                int recipeQty = rs.getInt("qty");

                int decrease = recipeQty * qtySold;

                PreparedStatement pstUpdate = conn.prepareStatement(
                        "UPDATE inventory SET stock = stock - ? WHERE id_item=?");

                pstUpdate.setInt(1, decrease);
                pstUpdate.setString(2, idItem);

                int rows = pstUpdate.executeUpdate();

                System.out.println(
                        "Updated " + idItem +
                        " | Decrease = " + decrease +
                        " | Rows = " + rows);

                pstUpdate.close();
            }

            if (!found) {
                System.out.println("Recipe NOT found for " + idProduct);
            }

            rs.close();
            pstRecipe.close();
        }

    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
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

        jDialog1 = new javax.swing.JDialog();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelproduk = new javax.swing.JTable();
        bdone = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jDialog2 = new javax.swing.JDialog();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        ltotalcheckout = new javax.swing.JLabel();
        lchange = new javax.swing.JLabel();
        tpaid = new javax.swing.JTextField();
        bcalculate = new javax.swing.JButton();
        bsubmit = new javax.swing.JButton();
        bcancel = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        tidproduct = new javax.swing.JTextField();
        bcari = new javax.swing.JButton();
        QTY = new javax.swing.JLabel();
        tqty = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableinvoice = new javax.swing.JTable();
        badd = new javax.swing.JButton();
        bdelete = new javax.swing.JButton();
        bedit = new javax.swing.JButton();
        QTY1 = new javax.swing.JLabel();
        tprice = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        tproduk = new javax.swing.JTextField();
        bcheckout = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        mstaff = new javax.swing.JMenuItem();
        msupplier = new javax.swing.JMenuItem();
        minventory = new javax.swing.JMenuItem();
        mproduct = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        mpurchase = new javax.swing.JMenuItem();
        minvoice = new javax.swing.JMenuItem();
        mrecipe = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        rpurchase = new javax.swing.JMenuItem();
        rsales = new javax.swing.JMenuItem();
        rprofit = new javax.swing.JMenuItem();
        rinventory = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();

        jDialog1.getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tabelproduk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelproduk.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelprodukMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabelproduk);

        jDialog1.getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 54, 448, 215));

        bdone.setText("DONE");
        bdone.addActionListener(this::bdoneActionPerformed);
        jDialog1.getContentPane().add(bdone, new org.netbeans.lib.awtextra.AbsoluteConstraints(382, 287, -1, -1));
        jDialog1.getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 460, 330));

        jDialog2.getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel4.setText("CHECKOUT");
        jDialog2.getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(43, 6, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("Total");
        jDialog2.getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 72, 48, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Payed");
        jDialog2.getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 115, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Change");
        jDialog2.getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 158, -1, -1));

        ltotalcheckout.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        ltotalcheckout.setText("jLabel8");
        jDialog2.getContentPane().add(ltotalcheckout, new org.netbeans.lib.awtextra.AbsoluteConstraints(128, 72, -1, -1));

        lchange.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lchange.setText("jLabel8");
        jDialog2.getContentPane().add(lchange, new org.netbeans.lib.awtextra.AbsoluteConstraints(128, 158, -1, -1));
        jDialog2.getContentPane().add(tpaid, new org.netbeans.lib.awtextra.AbsoluteConstraints(128, 118, 135, -1));

        bcalculate.setText("Calculate");
        bcalculate.addActionListener(this::bcalculateActionPerformed);
        jDialog2.getContentPane().add(bcalculate, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 213, -1, -1));

        bsubmit.setText("Submit");
        bsubmit.addActionListener(this::bsubmitActionPerformed);
        jDialog2.getContentPane().add(bsubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(101, 213, -1, -1));

        bcancel.setText("Cancel");
        bcancel.addActionListener(this::bcancelActionPerformed);
        jDialog2.getContentPane().add(bcancel, new org.netbeans.lib.awtextra.AbsoluteConstraints(191, 213, -1, -1));
        jDialog2.getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 240));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(new java.awt.Dimension(1920, 1080));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("INVOICE");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Product Id");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 56, -1, -1));
        getContentPane().add(tidproduct, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 60, 123, -1));

        bcari.setText("CARI");
        bcari.addActionListener(this::bcariActionPerformed);
        getContentPane().add(bcari, new org.netbeans.lib.awtextra.AbsoluteConstraints(306, 60, -1, -1));

        QTY.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        QTY.setText("Quantity");
        getContentPane().add(QTY, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 183, -1, -1));
        getContentPane().add(tqty, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 187, 207, -1));

        tableinvoice.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tableinvoice.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableinvoiceMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableinvoice);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 274, 372, 241));

        badd.setText("ADD");
        badd.addActionListener(this::baddActionPerformed);
        getContentPane().add(badd, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 233, -1, -1));

        bdelete.setText("DELETE");
        bdelete.addActionListener(this::bdeleteActionPerformed);
        getContentPane().add(bdelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(194, 233, -1, -1));

        bedit.setText("EDIT");
        bedit.addActionListener(this::beditActionPerformed);
        getContentPane().add(bedit, new org.netbeans.lib.awtextra.AbsoluteConstraints(104, 233, -1, -1));

        QTY1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        QTY1.setText("Price");
        getContentPane().add(QTY1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 139, -1, -1));
        getContentPane().add(tprice, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 143, 207, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Product Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 95, -1, -1));
        getContentPane().add(tproduk, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 99, 207, -1));

        bcheckout.setText("CHECKOUT");
        bcheckout.addActionListener(this::bcheckoutActionPerformed);
        getContentPane().add(bcheckout, new org.netbeans.lib.awtextra.AbsoluteConstraints(284, 233, -1, -1));

        jButton1.setText("HOME");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, -1, -1));
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jMenu1.setText("Menu");

        mstaff.setText("Staff");
        mstaff.addActionListener(this::mstaffActionPerformed);
        jMenu1.add(mstaff);

        msupplier.setText("Supplier");
        msupplier.addActionListener(this::msupplierActionPerformed);
        jMenu1.add(msupplier);

        minventory.setText("Inventory");
        minventory.addActionListener(this::minventoryActionPerformed);
        jMenu1.add(minventory);

        mproduct.setText("Product");
        mproduct.addActionListener(this::mproductActionPerformed);
        jMenu1.add(mproduct);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Transaction");

        mpurchase.setText("Purchase");
        mpurchase.addActionListener(this::mpurchaseActionPerformed);
        jMenu2.add(mpurchase);

        minvoice.setText("Invoice");
        minvoice.addActionListener(this::minvoiceActionPerformed);
        jMenu2.add(minvoice);

        mrecipe.setText("Recipe");
        mrecipe.addActionListener(this::mrecipeActionPerformed);
        jMenu2.add(mrecipe);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Report");

        rpurchase.setText("Purchase");
        rpurchase.addActionListener(this::rpurchaseActionPerformed);
        jMenu3.add(rpurchase);

        rsales.setText("Sales");
        rsales.addActionListener(this::rsalesActionPerformed);
        jMenu3.add(rsales);

        rprofit.setText("Profit");
        rprofit.addActionListener(this::rprofitActionPerformed);
        jMenu3.add(rprofit);

        rinventory.setText("inventory");
        rinventory.addActionListener(this::rinventoryActionPerformed);
        jMenu3.add(rinventory);

        jMenuBar1.add(jMenu3);

        jMenu4.setText("View");
        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void baddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_baddActionPerformed
        // TODO add your handling code here:
         DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

    String idProduct =  tidproduct.getText();
    String productName =  tproduk.getText();  // or lblProduct.getText()

    int price = Integer.parseInt(tprice.getText());
    int qty = Integer.parseInt(tqty.getText());

    int subtotal = price * qty;
    
    System.out.println("ID Product : " + idProduct);
    System.out.println("Product    : " + productName);

    model.addRow(new Object[]{
        idProduct,
        productName,
        price,
        qty,
        subtotal
    });
    }//GEN-LAST:event_baddActionPerformed

    private void beditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_beditActionPerformed
        // TODO add your handling code here:
         int row = tableinvoice.getSelectedRow();

    if (row == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please select an item first.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

    String idProduct =  tidproduct.getText();
    String productName =  tproduk.getText(); 

    int price = Integer.parseInt(tprice.getText());
    int qty = Integer.parseInt(tqty.getText());

    int subtotal = price * qty;

    model.setValueAt(idProduct, row, 0);
    model.setValueAt(productName, row, 1);
    model.setValueAt(price, row, 2);
    model.setValueAt(qty, row, 3);
    model.setValueAt(subtotal, row, 4);
    }//GEN-LAST:event_beditActionPerformed

    private void bdeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdeleteActionPerformed
        // TODO add your handling code here:
        DefaultTableModel model = (DefaultTableModel) tableinvoice.getModel();

int row = tableinvoice.getSelectedRow();

if(row != -1){
    model.removeRow(row);
}
    }//GEN-LAST:event_bdeleteActionPerformed

    private void tableinvoiceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableinvoiceMouseClicked
        // TODO add your handling code here:
         int row = tableinvoice.getSelectedRow();

    tproduk.setText(tableinvoice.getValueAt(row, 0).toString());
    tidproduct.setText(tableinvoice.getValueAt(row, 1).toString());
    tprice.setText(tableinvoice.getValueAt(row, 2).toString());
    tqty.setText(tableinvoice.getValueAt(row, 3).toString());
    
    tproduk.setEnabled(false);
    tidproduct.setEnabled(false);
    tprice.setEnabled(false);
    }//GEN-LAST:event_tableinvoiceMouseClicked

    private void bcariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bcariActionPerformed
        // TODO add your handling code here:
        try {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Harga");

        Connection conn = koneksi.getConnection();
        String sql = "SELECT * FROM product";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_product"),
                rs.getString("product_name"),
                rs.getInt("price")
            });
        }

        tabelproduk.setModel(model);
        tabelproduk.revalidate();
        tabelproduk.repaint();
        jDialog1.pack();
        jDialog1.setVisible(true);


    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_bcariActionPerformed

    private void tabelprodukMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelprodukMouseClicked
        // TODO add your handling code here:
        int row = tabelproduk.getSelectedRow();
        
        tproduk.setText(tabelproduk.getValueAt(row, 1).toString());
        tidproduct.setText(tabelproduk.getValueAt(row, 0).toString());
        tprice.setText(tabelproduk.getValueAt(row, 2).toString()); 
        tproduk.setEnabled(false);
        tidproduct.setEnabled(false);
        tprice.setEnabled(false);
    }//GEN-LAST:event_tabelprodukMouseClicked

    private void bcheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bcheckoutActionPerformed
        // TODO add your handling code here:
        
    int total = getGrandTotal();

    ltotalcheckout.setText(String.valueOf(total));
    lchange.setText("0");
    tpaid.setText("");

    jDialog2.pack();
    jDialog2.setLocationRelativeTo(this);
    jDialog2.setVisible(true);
    }//GEN-LAST:event_bcheckoutActionPerformed

    private void bcalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bcalculateActionPerformed
        // TODO add your handling code here:
try {

        int total = getGrandTotal();
        int paid = Integer.parseInt(tpaid.getText());

        if (paid < total) {
            javax.swing.JOptionPane.showMessageDialog(this, "Amount paid is not enough!");
            return;
        }

        int change = paid - total;

        ltotalcheckout.setText(String.valueOf(total));
        lchange.setText(String.valueOf(change));

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
    }

    }//GEN-LAST:event_bcalculateActionPerformed

    private void bdoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdoneActionPerformed
        // TODO add your handling code here:
    jDialog1.dispose();    
    }//GEN-LAST:event_bdoneActionPerformed

    private void bcancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bcancelActionPerformed
        // TODO add your handling code here:
    jDialog2.dispose();        
    }//GEN-LAST:event_bcancelActionPerformed

    private void bsubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bsubmitActionPerformed
        // TODO add your handling code here:
int idInvoice = saveInvoice();

if (idInvoice != -1) {

    saveInvoiceDetail(idInvoice);

    updateInventory();

    javax.swing.JOptionPane.showMessageDialog(this, "Transaction Successful!");

}
    }//GEN-LAST:event_bsubmitActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        dashboard db = new dashboard();
        db.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void mstaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mstaffActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        staff sf = new staff();
        sf.setVisible(true);
    }//GEN-LAST:event_mstaffActionPerformed

    private void msupplierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_msupplierActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        supplier sp = new supplier();
        sp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_msupplierActionPerformed

    private void minventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_minventoryActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        inventory i = new inventory();
        i.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_minventoryActionPerformed

    private void mproductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mproductActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        product p = new product();
        p.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_mproductActionPerformed

    private void mpurchaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mpurchaseActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        purchase pu = new purchase();
        pu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_mpurchaseActionPerformed

    private void minvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_minvoiceActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        invoice in = new invoice();
        in.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_minvoiceActionPerformed

    private void mrecipeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mrecipeActionPerformed
        // TODO add your handling code here:
        if (!session.role.equals("Admin")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Access denied.");
            return;
        }

        recipe re = new recipe();
        re.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_mrecipeActionPerformed

    private void rpurchaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rpurchaseActionPerformed
        // TODO add your handling code here:
        purchasereport pr = new purchasereport();
        pr.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rpurchaseActionPerformed

    private void rsalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rsalesActionPerformed
        // TODO add your handling code here:
        salesreport sr = new salesreport();
        sr.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rsalesActionPerformed

    private void rprofitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rprofitActionPerformed
        // TODO add your handling code here:
        profitreport pr = new profitreport();
        pr.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rprofitActionPerformed

    private void rinventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rinventoryActionPerformed
        // TODO add your handling code here:
        inventoryreport ir = new inventoryreport();
        ir.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rinventoryActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new invoice().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel QTY;
    private javax.swing.JLabel QTY1;
    private javax.swing.JButton badd;
    private javax.swing.JButton bcalculate;
    private javax.swing.JButton bcancel;
    private javax.swing.JButton bcari;
    private javax.swing.JButton bcheckout;
    private javax.swing.JButton bdelete;
    private javax.swing.JButton bdone;
    private javax.swing.JButton bedit;
    private javax.swing.JButton bsubmit;
    private javax.swing.JButton jButton1;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JDialog jDialog2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lchange;
    private javax.swing.JLabel ltotalcheckout;
    private javax.swing.JMenuItem minventory;
    private javax.swing.JMenuItem minvoice;
    private javax.swing.JMenuItem mproduct;
    private javax.swing.JMenuItem mpurchase;
    private javax.swing.JMenuItem mrecipe;
    private javax.swing.JMenuItem mstaff;
    private javax.swing.JMenuItem msupplier;
    private javax.swing.JMenuItem rinventory;
    private javax.swing.JMenuItem rprofit;
    private javax.swing.JMenuItem rpurchase;
    private javax.swing.JMenuItem rsales;
    private javax.swing.JTable tabelproduk;
    private javax.swing.JTable tableinvoice;
    private javax.swing.JTextField tidproduct;
    private javax.swing.JTextField tpaid;
    private javax.swing.JTextField tprice;
    private javax.swing.JTextField tproduk;
    private javax.swing.JTextField tqty;
    // End of variables declaration//GEN-END:variables
}
