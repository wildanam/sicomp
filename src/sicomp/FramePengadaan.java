/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sicomp;

import java.awt.Color;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import static sicomp.MainWindow.formattedDate;
import static sicomp.MainWindow.indonesia;
import static sicomp.MainWindow.indonesiaLocale;
import static sicomp.MainWindow.jTablePengadaan;
import static sicomp.MainWindow.parse;
import static sicomp.MainWindow.tampilkanTableDiMain;

/**
 *
 * @author ASUS
 */

public class FramePengadaan extends javax.swing.JFrame {

	FrameKonfirmasiPengadaan frameKonfirmasiPengadaan;

	/**
	 * Creates new form FramePengadaan
	 */
	public FramePengadaan() {
		initComponents();
		frameKonfirmasiPengadaan = new FrameKonfirmasiPengadaan();

		txtFieldTanggalPengadaan.setText(formattedDate);

		// set text alignment in column
		DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
		centerRenderer.setHorizontalAlignment(JLabel.CENTER);
		jTable1.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
		jTable1.getColumnModel().getColumn(3).setCellRenderer(rightRenderer);
		jTable1.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
		// set column width
		jTable1.getColumnModel().getColumn(0).setPreferredWidth(5);
		jTable1.getColumnModel().getColumn(1).setPreferredWidth(200);
		jTable1.getColumnModel().getColumn(2).setPreferredWidth(100);
		jTable1.getColumnModel().getColumn(3).setPreferredWidth(10);

		jTable1.getTableHeader().setBackground(Color.decode("#b2b2b2"));
		jTable1.setGridColor(Color.decode("#b2b2b2"));
	}

	public static void cari(Connection conn, int idSupplier) throws SQLException {
		String input = txtFieldCariPengadaan.getText();
		String kategori = String.valueOf(cboxCategoryPengadaan.getSelectedItem());
		String sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGABELI FROM stok_komponen "
				+ "WHERE PART_ID IN (SELECT PART_ID FROM mengirim_komponen "
				+ "WHERE SUPP_ID = " + idSupplier + ") "
				+ "AND PART_NAMA LIKE '%" + input + "%' "
				+ "AND PART_KATEGORI = '" + kategori + "';";	
		if (input.equals("") && ! kategori.equals("Semua Kategori")) {
			sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGABELI FROM stok_komponen "
					+ "WHERE PART_ID IN (SELECT PART_ID FROM mengirim_komponen "
					+ "WHERE SUPP_ID = " + idSupplier + ") "
					+ "AND PART_KATEGORI = '" + kategori + "';";	
		} else if (! input.equals("") && kategori.equals("Semua Kategori")) {
			sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGABELI FROM stok_komponen "
					+ "WHERE PART_ID IN (SELECT PART_ID FROM mengirim_komponen "
					+ "WHERE SUPP_ID = " + idSupplier + ") "
					+ "AND PART_NAMA LIKE '%" + input + "%';";
		} else if (input.equals("") && kategori.equals("Semua Kategori")) {
			sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGABELI FROM stok_komponen "
					+ "WHERE PART_ID IN (SELECT PART_ID FROM mengirim_komponen "
					+ "WHERE SUPP_ID = " + idSupplier + ");";
		}

		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
		model.setRowCount(0);
		Object[] baris = new Object[5];

		while (rs.next()) {
			baris[0] = rs.getObject(1);
			baris[1] = rs.getObject(2);
			baris[2] = rs.getObject(3);
			baris[3] = rs.getObject(4);
			baris[4] = indonesia.format(rs.getObject(5));
			model.addRow(baris);
		}
	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtFieldHargaPengadaan = new javax.swing.JTextField();
        txtFieldTanggalPengadaan = new javax.swing.JTextField();
        txtTanggal2 = new javax.swing.JLabel();
        cboxCategoryPengadaan = new javax.swing.JComboBox<>();
        txtFieldCariPengadaan = new javax.swing.JTextField();
        txtCari3 = new javax.swing.JLabel();
        iconMouse2 = new javax.swing.JLabel();
        txtSIComp2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnCheckout = new javax.swing.JButton();
        jSpinner1 = new javax.swing.JSpinner();
        txtJumlah = new javax.swing.JLabel();
        btnCart = new javax.swing.JButton();
        jLabelNamaSupplier = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(726, 506));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtFieldHargaPengadaan.setEditable(false);
        txtFieldHargaPengadaan.setBackground(new java.awt.Color(60, 64, 72));
        txtFieldHargaPengadaan.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        txtFieldHargaPengadaan.setForeground(new java.awt.Color(255, 255, 255));
        txtFieldHargaPengadaan.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtFieldHargaPengadaan.setText("Rp0");
        jPanel1.add(txtFieldHargaPengadaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 70, 320, 82));

        txtFieldTanggalPengadaan.setEditable(false);
        txtFieldTanggalPengadaan.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel1.add(txtFieldTanggalPengadaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 10, 130, -1));

        txtTanggal2.setText(" Tanggal:");
        jPanel1.add(txtTanggal2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 10, -1, 20));

        cboxCategoryPengadaan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua Kategori", "GPU", "Keyboard", "Motherboard", "Mouse", "Processor", "RAM" }));
        cboxCategoryPengadaan.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboxCategoryPengadaanItemStateChanged(evt);
            }
        });
        jPanel1.add(cboxCategoryPengadaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 100, 130, -1));

        txtFieldCariPengadaan.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtFieldCariPengadaanCaretUpdate(evt);
            }
        });
        jPanel1.add(txtFieldCariPengadaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 210, -1));

        txtCari3.setText("Cari");
        jPanel1.add(txtCari3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        iconMouse2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _mouse_.png"))); // NOI18N
        jPanel1.add(iconMouse2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 37, -1));

        txtSIComp2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        txtSIComp2.setText("SI Comp");
        jPanel1.add(txtSIComp2, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 6, -1, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Kategori", "Stok Bimiliki", "Harga Beli"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setShowGrid(true);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 680, 170));

        btnCheckout.setBackground(new java.awt.Color(0, 171, 179));
        btnCheckout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCheckout.setForeground(new java.awt.Color(0, 0, 0));
        btnCheckout.setText("Checkout");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });
        jPanel1.add(btnCheckout, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 380, 140, 70));

        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        jSpinner1.setEnabled(false);
        jPanel1.add(jSpinner1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 70, -1));

        txtJumlah.setText("Jumlah");
        jPanel1.add(txtJumlah, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, -1, 20));

        btnCart.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCart.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _cart_.png"))); // NOI18N
        btnCart.setText("+");
        btnCart.setToolTipText("Add to Cart");
        btnCart.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCartActionPerformed(evt);
            }
        });
        jPanel1.add(btnCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 410, 120, -1));

        jLabelNamaSupplier.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabelNamaSupplier.setText("Nama Supplier");
        jPanel1.add(jLabelNamaSupplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 210, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 700, 480));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtFieldCariPengadaanCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtFieldCariPengadaanCaretUpdate
		try {
			// TODO add your handling code here:
			int selectedRow = MainWindow.jTablePengadaan.getSelectedRow();
			DefaultTableModel model = (DefaultTableModel) MainWindow.jTablePengadaan.getModel();
			int supplierID = (int) model.getValueAt(selectedRow, 0);
			cari(ToDatabase.connectToDB(), supplierID);
		} catch (SQLException ex) {
			Logger.getLogger(FramePengadaan.class.getName()).log(Level.SEVERE, null, ex);
		}
    }//GEN-LAST:event_txtFieldCariPengadaanCaretUpdate

    private void cboxCategoryPengadaanItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboxCategoryPengadaanItemStateChanged
		try {
			// TODO add your handling code here:
			int selectedRow = MainWindow.jTablePengadaan.getSelectedRow();
			DefaultTableModel model = (DefaultTableModel) MainWindow.jTablePengadaan.getModel();
			int supplierID = (int) model.getValueAt(selectedRow, 0);
			cari(ToDatabase.connectToDB(), supplierID);
		} catch (SQLException ex) {
			Logger.getLogger(FramePengadaan.class.getName()).log(Level.SEVERE, null, ex);
		}
    }//GEN-LAST:event_cboxCategoryPengadaanItemStateChanged

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
		jSpinner1.setEnabled(true);
		// set spinner otomatis nilainya 1
		jSpinner1.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
    }//GEN-LAST:event_jTable1MouseClicked

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
		frameKonfirmasiPengadaan.setVisible(true);
		frameKonfirmasiPengadaan.tampil();
    }//GEN-LAST:event_btnCheckoutActionPerformed

	public static void tambahPembelian(Connection conn, int jumlahBarang, String namaBarang) {
		try {
			String sql = "UPDATE stok_komponen SET PART_STOK = PART_STOK + " + jumlahBarang + " WHERE PART_NAMA = '" + namaBarang + "';";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);
		} catch (SQLException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		}
	}
    private void btnCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCartActionPerformed
		try {
			int selectedRow = jTable1.getSelectedRow();
			// dieksekusi hanya jika user menselect table dan jumlah pembelian != 0
			if (selectedRow >= 0 && (Integer) jSpinner1.getValue() != 0) {
				DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
				String namaBarang = String.valueOf(model.getValueAt(selectedRow, 1));
				int jumlahBarang = (Integer) jSpinner1.getValue();
				BigDecimal hargaBarang = parse(String.valueOf(model.getValueAt(selectedRow, 4)), indonesiaLocale);
				int hargaBarangInt = hargaBarang.intValue();
				int subTotalBarang = jumlahBarang * hargaBarangInt;

				if (! frameKonfirmasiPengadaan.cartStok.daftarBarang.contains(namaBarang)) {
					frameKonfirmasiPengadaan.cartStok.daftarBarang.add(namaBarang);
					frameKonfirmasiPengadaan.cartStok.daftarJumlahBarang.add(jumlahBarang);
					frameKonfirmasiPengadaan.cartStok.daftarHargaBarang.add(hargaBarangInt);
					frameKonfirmasiPengadaan.cartStok.daftarSubtotalBarang.add(subTotalBarang);
				} else { // kalo user beli barang yg sama
					int indexOfdaftarJumlahBarang = frameKonfirmasiPengadaan.cartStok.daftarBarang.indexOf(namaBarang);
					int totalJumlahBarang = frameKonfirmasiPengadaan.cartStok.daftarJumlahBarang.get(indexOfdaftarJumlahBarang) + jumlahBarang;
					frameKonfirmasiPengadaan.cartStok.daftarJumlahBarang.set(indexOfdaftarJumlahBarang, totalJumlahBarang);

					int indexOfdaftarHargaBarang = frameKonfirmasiPengadaan.cartStok.daftarBarang.indexOf(namaBarang);
					frameKonfirmasiPengadaan.cartStok.daftarHargaBarang.set(indexOfdaftarHargaBarang, hargaBarangInt);

					int indexOfdaftarSubtotalBarang = frameKonfirmasiPengadaan.cartStok.daftarBarang.indexOf(namaBarang);
					int totalSubtotalBarang = frameKonfirmasiPengadaan.cartStok.daftarSubtotalBarang.get(indexOfdaftarSubtotalBarang) + subTotalBarang;
					frameKonfirmasiPengadaan.cartStok.daftarSubtotalBarang.set(indexOfdaftarSubtotalBarang, totalSubtotalBarang);
				}

				int hargaTotal = 0;
				for (int i = 0; i < frameKonfirmasiPengadaan.cartStok.daftarSubtotalBarang.size(); i++) {
					hargaTotal += frameKonfirmasiPengadaan.cartStok.daftarSubtotalBarang.get(i);
				}

				String hargaTotalStr = indonesia.format(hargaTotal);
				txtFieldHargaPengadaan.setText(hargaTotalStr);

				jSpinner1.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

				tambahPembelian(ToDatabase.connectToDB(), jumlahBarang, namaBarang);

				tampilkanTableDiMain(ToDatabase.connectToDB());

				int selectedRowTabelPengadaan = jTablePengadaan.getSelectedRow();
				DefaultTableModel model2 = (DefaultTableModel) jTablePengadaan.getModel();
				// lihat detail supplier sesuai yg dipilih berdasarkan id
				int supplierID = (int) model2.getValueAt(selectedRowTabelPengadaan, 0);
				frameKonfirmasiPengadaan.cartStok.idSupplier = supplierID;
				System.out.println(supplierID);
				ToDatabase.tampilDetailSupplier(ToDatabase.connectToDB(), supplierID);

			}
		} catch (ParseException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		} catch (SQLException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		}
    }//GEN-LAST:event_btnCartActionPerformed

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
		} catch (ClassNotFoundException ex) {
			java.util.logging.Logger.getLogger(FramePengadaan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		} catch (InstantiationException ex) {
			java.util.logging.Logger.getLogger(FramePengadaan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		} catch (IllegalAccessException ex) {
			java.util.logging.Logger.getLogger(FramePengadaan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		} catch (javax.swing.UnsupportedLookAndFeelException ex) {
			java.util.logging.Logger.getLogger(FramePengadaan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
		}
		//</editor-fold>

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new FramePengadaan().setVisible(true);
			}
		});
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton btnCart;
    private javax.swing.JButton btnCheckout;
    public static javax.swing.JComboBox<String> cboxCategoryPengadaan;
    private javax.swing.JLabel iconMouse2;
    public static javax.swing.JLabel jLabelNamaSupplier;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner1;
    public static javax.swing.JTable jTable1;
    private javax.swing.JLabel txtCari3;
    public static javax.swing.JTextField txtFieldCariPengadaan;
    public static javax.swing.JTextField txtFieldHargaPengadaan;
    private javax.swing.JTextField txtFieldTanggalPengadaan;
    private javax.swing.JLabel txtJumlah;
    private javax.swing.JLabel txtSIComp2;
    private javax.swing.JLabel txtTanggal2;
    // End of variables declaration//GEN-END:variables
}
