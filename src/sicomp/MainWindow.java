/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sicomp;

import com.formdev.flatlaf.FlatLightLaf;
import functions.ComboBoxItems;
import java.awt.Color;
import java.awt.Component;
import java.math.BigDecimal;
import javax.swing.UIManager;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableColumn;
import javax.swing.text.TableView.TableCell;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

/**
 *
 * @author ASUS
 */
public class MainWindow extends javax.swing.JFrame {

	private final String URL = "jdbc:mariadb://localhost:3306/tokopc_db";
	private final String USERNAME = "root";
	private final String PASSWORD = "";

	// currency formatter
	public static Locale indonesiaLocale = new Locale("in", "ID");
	public static NumberFormat indonesia = NumberFormat.getCurrencyInstance(indonesiaLocale);

	// current date
	public static Date date = new Date();
	public static SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
	public static String formattedDate = dateFormat.format(date);

	FrameKonfirmasiPenjualan frameKonfirm;
	FrameKonfirmasiService frameKonfirmService;
	FramePengadaan framePengadaan;
	FrameTambahCustomer frameTambahCustomer;

	/**
	 * Creates new form MainWindow
	 */
	public MainWindow() {
		try {
			initComponents();
			frameKonfirm = new FrameKonfirmasiPenjualan();
			frameKonfirmService = new FrameKonfirmasiService();
			framePengadaan = new FramePengadaan();
			frameTambahCustomer = new FrameTambahCustomer();

			// fill combo box items
			ComboBoxItems.isiComboBox();

			// autocomplete search in combo box
			AutoCompleteDecorator.decorate(jComboBoxNamaCustomer);
			AutoCompleteDecorator.decorate(jComboBoxNamaCustomer2);

			// set tanggal
			txtFieldTanggal.setText(formattedDate);
			txtFieldTanggalServis.setText(formattedDate);
			txtFieldTanggalPengadaan.setText(formattedDate);
			txtFieldTanggalCustomer.setText(formattedDate);
			
			// ========================= TABEL PENJUALAN =========================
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

			// ========================= TABEL SERVIS =========================
			// set text alignment in column
			jTableServis.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
			jTableServis.getColumnModel().getColumn(2).setCellRenderer(rightRenderer);
			jTableServis.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
			// set column width
			jTableServis.getColumnModel().getColumn(0).setPreferredWidth(5);
			jTableServis.getColumnModel().getColumn(1).setPreferredWidth(100);
			jTableServis.getColumnModel().getColumn(2).setPreferredWidth(50);
			jTableServis.getColumnModel().getColumn(3).setPreferredWidth(100);
			jTableServis.getColumnModel().getColumn(4).setPreferredWidth(10);

			jTableServis.getTableHeader().setBackground(Color.decode("#b2b2b2"));
			jTableServis.setGridColor(Color.decode("#b2b2b2"));

			// ========================= TABEL PENGADAAN =========================
			// set text alignment in column
			jTablePengadaan.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
			// set column width
			jTablePengadaan.getColumnModel().getColumn(0).setPreferredWidth(5);
			jTablePengadaan.getColumnModel().getColumn(1).setPreferredWidth(100);
			jTablePengadaan.getColumnModel().getColumn(2).setPreferredWidth(100);
			jTablePengadaan.getColumnModel().getColumn(3).setPreferredWidth(100);

			jTablePengadaan.getTableHeader().setBackground(Color.decode("#b2b2b2"));
			jTablePengadaan.setGridColor(Color.decode("#b2b2b2"));

			// ========================= TABEL CUSTOMER =========================
			// set text alignment in column
			jTableCustomer.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
			// set column width
			jTableCustomer.getColumnModel().getColumn(0).setPreferredWidth(5);
			jTableCustomer.getColumnModel().getColumn(1).setPreferredWidth(200);
			jTableCustomer.getColumnModel().getColumn(2).setPreferredWidth(100);

			jTableCustomer.getTableHeader().setBackground(Color.decode("#b2b2b2"));
			jTableCustomer.setGridColor(Color.decode("#b2b2b2"));


			tampil(ToDatabase.connectToDB());
			tampilServis(ToDatabase.connectToDB());
			ToDatabase.tampilSupplier(ToDatabase.connectToDB());
			ToDatabase.tampilCustomer(ToDatabase.connectToDB());

			cBoxPilihKomponen.setEnabled(false);
			jSpinner2.setEnabled(false);
		} catch (SQLException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	public MainWindow(Cart o) {
		initComponents();
	}

	public static void tampil(Connection conn) throws SQLException {
		String sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGAJUAL FROM stok_komponen;";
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

	public static void tampilServis(Connection conn) throws SQLException {
		String sql = "SELECT SERVIS_ID, SERVIS_NAMA, SERVIS_HARGA FROM servis;";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) jTableServis.getModel();
		model.setRowCount(0);
		Object[] baris = new Object[4];

		while(rs.next()) {
			baris[0] = rs.getObject(1);
			baris[1] = rs.getObject(2);
			baris[2] = indonesia.format(rs.getObject(3));
			baris[3] = "-";
			model.addRow(baris);
		}
	}

	public static void cari(Connection conn) throws SQLException {
		String input = txtFieldCari.getText();
		String kategori = String.valueOf(cboxCategory.getSelectedItem());
		String sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGAJUAL "
				+ "FROM stok_komponen "
				+ "WHERE PART_NAMA LIKE '%" + input + "%' AND PART_KATEGORI = '" + kategori + "';";
		if (input.equals("") && ! kategori.equals("Semua Kategori")) {
			sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGAJUAL "
					+ "FROM stok_komponen "
					+ "WHERE PART_KATEGORI = '" + kategori + "';";
		} else if (! input.equals("") && kategori.equals("Semua Kategori")) {
			sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGAJUAL "
					+ "FROM stok_komponen "
					+ "WHERE PART_NAMA LIKE '%" + input + "%';";
		} else if (input.equals("") && kategori.equals("Semua Kategori")) {
			sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGAJUAL "
					+ "FROM stok_komponen;";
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

	public static BigDecimal parse(final String amount, final Locale locale) throws ParseException {
		final NumberFormat format = NumberFormat.getNumberInstance(locale);
		if (format instanceof DecimalFormat) {
			((DecimalFormat) format).setParseBigDecimal(true);
		}
		return (BigDecimal) format.parse(amount.replaceAll("[^\\d.,]",""));
	}

	/**
	 * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated by the Form Editor.
	 */
	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tab = new javax.swing.JTabbedPane();
        panelPenjualan = new javax.swing.JPanel();
        iconMouse = new javax.swing.JLabel();
        txtSIComp = new javax.swing.JLabel();
        txtCari = new javax.swing.JLabel();
        txtFieldCari = new javax.swing.JTextField();
        cboxCategory = new javax.swing.JComboBox<>();
        txtFieldHarga = new javax.swing.JTextField();
        txtTanggal = new javax.swing.JLabel();
        txtFieldTanggal = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        txtJumlah = new javax.swing.JLabel();
        jSpinner1 = new javax.swing.JSpinner();
        btnCart = new javax.swing.JButton();
        btnCheckout = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jComboBoxNamaCustomer = new javax.swing.JComboBox<>();
        panelSupplier = new javax.swing.JPanel();
        iconMouse1 = new javax.swing.JLabel();
        txtSIComp1 = new javax.swing.JLabel();
        txtFieldTanggalServis = new javax.swing.JTextField();
        txtTanggal1 = new javax.swing.JLabel();
        txtCari1 = new javax.swing.JLabel();
        txtFieldHargaService = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableServis = new javax.swing.JTable();
        btnCheckout1 = new javax.swing.JButton();
        cBoxPilihKomponen = new javax.swing.JComboBox<>();
        btnCart1 = new javax.swing.JButton();
        jSpinner2 = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxNamaCustomer2 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        txtSIComp2 = new javax.swing.JLabel();
        iconMouse2 = new javax.swing.JLabel();
        txtCari3 = new javax.swing.JLabel();
        txtFieldCariPengadaan = new javax.swing.JTextField();
        txtTanggal2 = new javax.swing.JLabel();
        txtFieldTanggalPengadaan = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTablePengadaan = new javax.swing.JTable();
        btnPilih = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        txtSIComp3 = new javax.swing.JLabel();
        iconMouse3 = new javax.swing.JLabel();
        txtCari4 = new javax.swing.JLabel();
        txtFieldCariCustomer = new javax.swing.JTextField();
        txtFieldTanggalCustomer = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTableCustomer = new javax.swing.JTable();
        btnTambahBaru = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        txtTanggal3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowFocusListener(new java.awt.event.WindowFocusListener() {
            public void windowGainedFocus(java.awt.event.WindowEvent evt) {
                formWindowGainedFocus(evt);
            }
            public void windowLostFocus(java.awt.event.WindowEvent evt) {
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelPenjualan.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        iconMouse.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _mouse_.png"))); // NOI18N
        panelPenjualan.add(iconMouse, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 37, -1));

        txtSIComp.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        txtSIComp.setText("SI Comp");
        panelPenjualan.add(txtSIComp, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 6, -1, -1));

        txtCari.setText("Cari");
        panelPenjualan.add(txtCari, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        txtFieldCari.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtFieldCariCaretUpdate(evt);
            }
        });
        panelPenjualan.add(txtFieldCari, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 220, -1));

        cboxCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua Kategori", "GPU", "Keyboard", "Motherboard", "Mouse", "Processor", "RAM" }));
        cboxCategory.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboxCategoryItemStateChanged(evt);
            }
        });
        panelPenjualan.add(cboxCategory, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 130, -1));

        txtFieldHarga.setEditable(false);
        txtFieldHarga.setBackground(new java.awt.Color(60, 64, 72));
        txtFieldHarga.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        txtFieldHarga.setForeground(new java.awt.Color(255, 255, 255));
        txtFieldHarga.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtFieldHarga.setText("Rp0");
        panelPenjualan.add(txtFieldHarga, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 70, 340, 82));

        txtTanggal.setText(" Tanggal:");
        panelPenjualan.add(txtTanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 10, -1, 20));

        txtFieldTanggal.setEditable(false);
        txtFieldTanggal.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        panelPenjualan.add(txtFieldTanggal, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, 140, -1));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Kategori", "Stok", "Harga"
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

        panelPenjualan.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 710, 200));

        txtJumlah.setText("Jumlah");
        panelPenjualan.add(txtJumlah, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, -1, 20));

        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        jSpinner1.setEnabled(false);
        panelPenjualan.add(jSpinner1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 390, 70, -1));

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
        panelPenjualan.add(btnCart, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, 120, -1));

        btnCheckout.setBackground(new java.awt.Color(0, 171, 179));
        btnCheckout.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCheckout.setForeground(new java.awt.Color(0, 0, 0));
        btnCheckout.setText("Checkout");
        btnCheckout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckoutActionPerformed(evt);
            }
        });
        panelPenjualan.add(btnCheckout, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 390, 170, 70));

        jLabel1.setText("Nama Customer:");
        panelPenjualan.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 40, 100, 20));

        panelPenjualan.add(jComboBoxNamaCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 40, 140, -1));

        tab.addTab("Penjualan", panelPenjualan);

        panelSupplier.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        iconMouse1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _mouse_.png"))); // NOI18N
        panelSupplier.add(iconMouse1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 37, -1));

        txtSIComp1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        txtSIComp1.setText("SI Comp");
        panelSupplier.add(txtSIComp1, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 6, -1, -1));

        txtFieldTanggalServis.setEditable(false);
        txtFieldTanggalServis.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        panelSupplier.add(txtFieldTanggalServis, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, 140, -1));

        txtTanggal1.setText(" Tanggal:");
        panelSupplier.add(txtTanggal1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 10, -1, 20));

        txtCari1.setText("Pilih Komponen");
        panelSupplier.add(txtCari1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        txtFieldHargaService.setEditable(false);
        txtFieldHargaService.setBackground(new java.awt.Color(60, 64, 72));
        txtFieldHargaService.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        txtFieldHargaService.setForeground(new java.awt.Color(255, 255, 255));
        txtFieldHargaService.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtFieldHargaService.setText("Rp0");
        panelSupplier.add(txtFieldHargaService, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 70, 340, 82));

        jTableServis.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nama", "Harga", "Komponen", "Qty"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableServis.setShowGrid(true);
        jTableServis.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableServisMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTableServis);

        panelSupplier.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 710, 150));

        btnCheckout1.setBackground(new java.awt.Color(0, 171, 179));
        btnCheckout1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCheckout1.setForeground(new java.awt.Color(0, 0, 0));
        btnCheckout1.setText("Checkout");
        btnCheckout1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckout1ActionPerformed(evt);
            }
        });
        panelSupplier.add(btnCheckout1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 390, 170, 70));

        cBoxPilihKomponen.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cBoxPilihKomponenItemStateChanged(evt);
            }
        });
        cBoxPilihKomponen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cBoxPilihKomponenMouseClicked(evt);
            }
        });
        panelSupplier.add(cBoxPilihKomponen, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, 280, -1));

        btnCart1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCart1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _cart_.png"))); // NOI18N
        btnCart1.setText("+");
        btnCart1.setToolTipText("Add to Cart");
        btnCart1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnCart1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCart1ActionPerformed(evt);
            }
        });
        panelSupplier.add(btnCart1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 120, 50));

        jSpinner2.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        panelSupplier.add(jSpinner2, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 380, 70, -1));

        jLabel2.setText("Nama Customer:");
        panelSupplier.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 40, 100, 20));

        panelSupplier.add(jComboBoxNamaCustomer2, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 40, 140, -1));

        tab.addTab("Servis", panelSupplier);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtSIComp2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        txtSIComp2.setText("SI Comp");
        jPanel1.add(txtSIComp2, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 6, -1, -1));

        iconMouse2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _mouse_.png"))); // NOI18N
        jPanel1.add(iconMouse2, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 37, -1));

        txtCari3.setText("Cari");
        jPanel1.add(txtCari3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        txtFieldCariPengadaan.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtFieldCariPengadaanCaretUpdate(evt);
            }
        });
        jPanel1.add(txtFieldCariPengadaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 220, -1));

        txtTanggal2.setText(" Tanggal:");
        jPanel1.add(txtTanggal2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 10, -1, 20));

        txtFieldTanggalPengadaan.setEditable(false);
        txtFieldTanggalPengadaan.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel1.add(txtFieldTanggalPengadaan, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, 140, -1));

        jTablePengadaan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID Supplier", "Nama", "Telepon", "Alamat"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTablePengadaan.setShowGrid(true);
        jTablePengadaan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTablePengadaanMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTablePengadaan);

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 710, 200));

        btnPilih.setBackground(new java.awt.Color(0, 171, 179));
        btnPilih.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPilih.setForeground(new java.awt.Color(0, 0, 0));
        btnPilih.setText("Pilih");
        btnPilih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPilihActionPerformed(evt);
            }
        });
        jPanel1.add(btnPilih, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 390, 170, 70));

        tab.addTab("Pengadaan", jPanel1);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtSIComp3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        txtSIComp3.setText("SI Comp");
        jPanel2.add(txtSIComp3, new org.netbeans.lib.awtextra.AbsoluteConstraints(61, 6, -1, -1));

        iconMouse3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon _mouse_.png"))); // NOI18N
        jPanel2.add(iconMouse3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 37, -1));

        txtCari4.setText("Cari");
        jPanel2.add(txtCari4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        txtFieldCariCustomer.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtFieldCariCustomerCaretUpdate(evt);
            }
        });
        jPanel2.add(txtFieldCariCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 220, -1));

        txtFieldTanggalCustomer.setEditable(false);
        txtFieldTanggalCustomer.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel2.add(txtFieldTanggalCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, 140, -1));

        jTableCustomer.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Nama", "No. Telepon"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableCustomer.setShowGrid(true);
        jTableCustomer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableCustomerMouseClicked(evt);
            }
        });
        jTableCustomer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTableCustomerKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTableCustomerKeyTyped(evt);
            }
        });
        jScrollPane4.setViewportView(jTableCustomer);

        jPanel2.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 710, 150));

        btnTambahBaru.setBackground(new java.awt.Color(96, 221, 52));
        btnTambahBaru.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTambahBaru.setForeground(new java.awt.Color(0, 0, 0));
        btnTambahBaru.setText("Tambah Baru");
        btnTambahBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahBaruActionPerformed(evt);
            }
        });
        jPanel2.add(btnTambahBaru, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, 170, 70));

        btnHapus.setBackground(new java.awt.Color(221, 52, 52));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(0, 0, 0));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });
        jPanel2.add(btnHapus, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 380, 170, 70));

        txtTanggal3.setText(" Tanggal:");
        jPanel2.add(txtTanggal3, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 10, -1, 20));

        tab.addTab("Customer", jPanel2);

        getContentPane().add(tab, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, 730, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

	public static void tambahPembelian(Connection conn, int jumlahBarang, String namaBarang) {
		try {
			String sql = "UPDATE stok_komponen SET PART_STOK = PART_STOK - " + jumlahBarang + " WHERE PART_NAMA = '" + namaBarang + "';";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);
		} catch (SQLException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	public static void tampilkanTableDiMain(Connection conn) throws SQLException {
		if (("".equals(txtFieldCari.getText())) && ("Semua Kategori".equals(cboxCategory.getSelectedItem()))) {
			tampil(conn);
		}
		else {
			cari(conn);
		}
	}

    private void formWindowGainedFocus(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowGainedFocus
        // TODO add your handling code here:
		frameKonfirm.setVisible(false);
    }//GEN-LAST:event_formWindowGainedFocus

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        try {
            // TODO add your handling code here:
            int response = JOptionPane.showConfirmDialog(rootPane, "Kamu yakin mau menghapus data ini?", "Menghapus Data", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (response == JOptionPane.YES_OPTION) {
                int selectedRow = jTableCustomer.getSelectedRow();
                DefaultTableModel model = (DefaultTableModel) jTableCustomer.getModel();
                int customer_id = (Integer) model.getValueAt(selectedRow, 0);
                int k = ToDatabase.hapusDataCustomer(ToDatabase.connectToDB(), customer_id);
                if (k > 0) {
                    ToDatabase.tampilCustomer(ToDatabase.connectToDB());
					ComboBoxItems.refreshIsiComboBox();
                } else {
                    JOptionPane.showMessageDialog(this, "Gagal menghapus data!");
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnTambahBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahBaruActionPerformed
        // TODO add your handling code here:
        frameTambahCustomer.setVisible(true);
    }//GEN-LAST:event_btnTambahBaruActionPerformed

    private void jTableCustomerKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTableCustomerKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTableCustomerKeyTyped

    private void jTableCustomerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTableCustomerKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            try {
                int selectedRow = jTableCustomer.getSelectedRow();
                DefaultTableModel model = (DefaultTableModel) jTableCustomer.getModel();
                int customerID = (int) model.getValueAt(selectedRow, 0);
                String nama = String.valueOf(model.getValueAt(selectedRow, 1));
                String tlp = String.valueOf(model.getValueAt(selectedRow, 2));

                String namaCustomerSebelumnya = ToDatabase.getNamaCustomer(ToDatabase.connectToDB(), customerID);
                String tlpCustomerSebelumnya = ToDatabase.getTlpCustomer(ToDatabase.connectToDB(), customerID);

                if (! nama.equals(namaCustomerSebelumnya) || ! tlp.equals(tlpCustomerSebelumnya)) {
                    int response = JOptionPane.showConfirmDialog(rootPane, "Kamu yakin ingin mengupdate data ini?", "Update data", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

                    if (response == JOptionPane.YES_OPTION) {
                        try {
                            int k = ToDatabase.updateDataCustomer(ToDatabase.connectToDB(), customerID, nama, tlp);
                            if (k > 0) {
                                ToDatabase.tampilCustomer(ToDatabase.connectToDB());
                                JOptionPane.showMessageDialog(rootPane, "Berhasil mengupdate data!");
								ComboBoxItems.refreshIsiComboBox();
                            } else {
                                JOptionPane.showMessageDialog(rootPane, "Gagal mengupdate data!");
                            }
                        } catch (SQLException ex) {
                            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jTableCustomerKeyPressed

    private void jTableCustomerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableCustomerMouseClicked

    }//GEN-LAST:event_jTableCustomerMouseClicked

    private void txtFieldCariCustomerCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtFieldCariCustomerCaretUpdate
		try {
			// TODO add your handling code here:
			ToDatabase.cariCustomer(ToDatabase.connectToDB());
		} catch (SQLException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		}
    }//GEN-LAST:event_txtFieldCariCustomerCaretUpdate

    private void btnPilihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihActionPerformed
        try {
            // TODO add your handling code here:
            int selectedRow = jTablePengadaan.getSelectedRow();
            DefaultTableModel model = (DefaultTableModel) jTablePengadaan.getModel();
            // ganti label jadi nama supplier
            String namaSupplier = model.getValueAt(selectedRow, 1).toString();
            FramePengadaan.jLabelNamaSupplier.setText(namaSupplier);
            // lihat detail supplier sesuai yg dipilih berdasarkan id
            int supplierID = (int) model.getValueAt(selectedRow, 0);
            // tampilin frame pengadaan
            framePengadaan.setVisible(true);
            // simpan id supplier di cart stok untuk merefresh tabel konfirmasi pengadaan
            ToDatabase.tampilDetailSupplier(ToDatabase.connectToDB(), supplierID);
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnPilihActionPerformed

    private void jTablePengadaanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTablePengadaanMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jTablePengadaanMouseClicked

    private void txtFieldCariPengadaanCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtFieldCariPengadaanCaretUpdate
		try {
			// TODO add your handling code here:
			ToDatabase.cariSupplier(ToDatabase.connectToDB());
		} catch (SQLException ex) {
			Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
		}
    }//GEN-LAST:event_txtFieldCariPengadaanCaretUpdate

    private void btnCart1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCart1ActionPerformed
        // TODO add your handling code here:
        try {
            int selected = jTableServis.getSelectedRow();
            // dieksekusi hanya jika user menselect table
            if (selected >= 4) {
                DefaultTableModel model = (DefaultTableModel) jTableServis.getModel();

                String namaService = String.valueOf(model.getValueAt(selected, 1));
                BigDecimal hargaService = parse(String.valueOf(model.getValueAt(selected, 2)), indonesiaLocale);
                int hargaServiceInt = hargaService.intValue();
                String namaKomponen = cBoxPilihKomponen.getSelectedItem().toString();
                int jumlahKomponen = (Integer) jSpinner2.getValue();
                int hargaKomponen = ToDatabase.getHargaJual(ToDatabase.connectToDB(), namaKomponen);
                int subTotalKomponen = jumlahKomponen * hargaKomponen;
                int subTotalService = hargaServiceInt + subTotalKomponen;

                if (! frameKonfirmService.cartService.daftarNamaService.contains(namaService)) {
                    frameKonfirmService.cartService.daftarNamaService.add(namaService);
                    frameKonfirmService.cartService.daftarHargaService.add(hargaServiceInt);
                    frameKonfirmService.cartService.daftarKomponen.add(namaKomponen);
                    frameKonfirmService.cartService.daftarQtyKomponen.add(jumlahKomponen);
                    frameKonfirmService.cartService.daftarHargaKomponen.add(hargaKomponen);
                    frameKonfirmService.cartService.daftarSubtotalKomponen.add(subTotalKomponen);
                    frameKonfirmService.cartService.daftarSubtotalService.add(subTotalService);
                } else { // kalo user beli barang yg sama
                    int indexOfdaftarJumlahKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
                    int totalJumlahKomponen = frameKonfirmService.cartService.daftarQtyKomponen.get(indexOfdaftarJumlahKomponen) + jumlahKomponen;
                    frameKonfirmService.cartService.daftarQtyKomponen.set(indexOfdaftarJumlahKomponen, totalJumlahKomponen);

                    int indexOfdaftarHargaKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
                    frameKonfirmService.cartService.daftarHargaKomponen.set(indexOfdaftarHargaKomponen, hargaKomponen);

                    int indexOfdaftarSubtotalKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
                    int totalSubtotalKomponen = frameKonfirmService.cartService.daftarSubtotalKomponen.get(indexOfdaftarSubtotalKomponen) + subTotalKomponen;
                    frameKonfirmService.cartService.daftarSubtotalKomponen.set(indexOfdaftarSubtotalKomponen, totalSubtotalKomponen);

                    int indexOfdaftarSubtotalService = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
                    int totalSubtotalService = frameKonfirmService.cartService.daftarSubtotalService.get(indexOfdaftarSubtotalKomponen) + subTotalService;
                    frameKonfirmService.cartService.daftarSubtotalService.set(indexOfdaftarSubtotalService, totalSubtotalService);
                }

                int hargaTotal = 0;
                for (int i = 0; i < frameKonfirmService.cartService.daftarSubtotalService.size(); i++) {
                    hargaTotal += frameKonfirmService.cartService.daftarSubtotalService.get(i);
                }

                String hargaTotalStr = indonesia.format(hargaTotal);
                txtFieldHargaService.setText(hargaTotalStr);

                tambahPembelian(ToDatabase.connectToDB(), jumlahKomponen, namaKomponen);

                tampilkanTableDiMain(ToDatabase.connectToDB());

                // masukin nilai yg ada di combo box & spinner ke table
                model.setValueAt(cBoxPilihKomponen.getSelectedItem().toString(), selected, 3);
                int indexKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
                model.setValueAt(frameKonfirmService.cartService.daftarQtyKomponen.get(indexKomponen), selected, 4);
                setMaksimumNilaiSpinnerServis(ToDatabase.connectToDB());
            } else if (selected < 4 && selected >= 0) {
                DefaultTableModel model = (DefaultTableModel) jTableServis.getModel();
				String namaService = String.valueOf(model.getValueAt(selected, 1));
				BigDecimal hargaService = parse(String.valueOf(model.getValueAt(selected, 2)), indonesiaLocale);
				int hargaServiceInt = hargaService.intValue();
				String namaKomponen = cBoxPilihKomponen.getSelectedItem().toString();
				int jumlahKomponen = 1;
				int hargaKomponen = ToDatabase.getHargaJual(ToDatabase.connectToDB(), namaKomponen);
				int subTotalKomponen = jumlahKomponen * hargaKomponen;
				int subTotalService = hargaServiceInt + subTotalKomponen;

//				System.out.println("eror ngga");
				if (! frameKonfirmService.cartService.daftarNamaService.contains(namaService)) {
					frameKonfirmService.cartService.daftarNamaService.add(namaService);
					frameKonfirmService.cartService.daftarHargaService.add(hargaServiceInt);
					frameKonfirmService.cartService.daftarKomponen.add(namaKomponen);
					frameKonfirmService.cartService.daftarQtyKomponen.add(jumlahKomponen);
					frameKonfirmService.cartService.daftarHargaKomponen.add(hargaKomponen);
					frameKonfirmService.cartService.daftarSubtotalKomponen.add(subTotalKomponen);
					frameKonfirmService.cartService.daftarSubtotalService.add(subTotalService);
				} else { // kalo user beli barang yg sama
					int indexOfdaftarJumlahKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
					int totalJumlahKomponen = frameKonfirmService.cartService.daftarQtyKomponen.get(indexOfdaftarJumlahKomponen) + jumlahKomponen;
					frameKonfirmService.cartService.daftarQtyKomponen.set(indexOfdaftarJumlahKomponen, totalJumlahKomponen);

					int indexOfdaftarHargaKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
					frameKonfirmService.cartService.daftarHargaKomponen.set(indexOfdaftarHargaKomponen, hargaKomponen);

					int indexOfdaftarSubtotalKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
					int totalSubtotalKomponen = frameKonfirmService.cartService.daftarSubtotalKomponen.get(indexOfdaftarSubtotalKomponen) + subTotalKomponen;
					frameKonfirmService.cartService.daftarSubtotalKomponen.set(indexOfdaftarSubtotalKomponen, totalSubtotalKomponen);

					int indexOfdaftarSubtotalService = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
					int totalSubtotalService = frameKonfirmService.cartService.daftarSubtotalService.get(indexOfdaftarSubtotalKomponen) + subTotalService;
					frameKonfirmService.cartService.daftarSubtotalService.set(indexOfdaftarSubtotalService, totalSubtotalService);
				}

				int hargaTotal = 0;
				for (int i = 0; i < frameKonfirmService.cartService.daftarSubtotalService.size(); i++) {
					hargaTotal += frameKonfirmService.cartService.daftarSubtotalService.get(i);
				}

				String hargaTotalStr = indonesia.format(hargaTotal);
				txtFieldHargaService.setText(hargaTotalStr);

				tambahPembelian(ToDatabase.connectToDB(), jumlahKomponen, namaKomponen);

				tampilkanTableDiMain(ToDatabase.connectToDB());

				// masukin nilai yg ada di combo box & spinner ke table
				//model.setValueAt(cBoxPilihKomponen.getSelectedItem().toString(), selected, 3);
				int indexKomponen = frameKonfirmService.cartService.daftarKomponen.indexOf(namaKomponen);
				model.setValueAt(frameKonfirmService.cartService.daftarQtyKomponen.get(indexKomponen), selected, 4);
				//setMaksimumNilaiSpinnerServis(ToDatabase.connectToDB());

				if (! model.getValueAt(selected, 4).toString().isEmpty()) {
					btnCart1.setEnabled(false);
				}

			}
        } catch (ParseException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnCart1ActionPerformed

    private void cBoxPilihKomponenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cBoxPilihKomponenMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_cBoxPilihKomponenMouseClicked

    private void cBoxPilihKomponenItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cBoxPilihKomponenItemStateChanged
        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            setMaksimumNilaiSpinnerServis(conn);
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_cBoxPilihKomponenItemStateChanged

    private void btnCheckout1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckout1ActionPerformed
        // TODO add your handling code here:
        frameKonfirmService.setVisible(true);
        frameKonfirmService.tampil();
    }//GEN-LAST:event_btnCheckout1ActionPerformed

    private void jTableServisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableServisMouseClicked

        try {
            cBoxPilihKomponen.removeAllItems();

            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            int selected = jTableServis.getSelectedRow();
            DefaultTableModel model = (DefaultTableModel) jTableServis.getModel();

			btnCart1.setEnabled(true);
			
			// ngisi combo box
            ArrayList<String> daftarKomponen = new ArrayList<>();
            if (String.valueOf(model.getValueAt(selected, 1)).contains("RAM")) {
                daftarKomponen = ServisKomponen.komponenRAM(conn);
                for (String komponen : daftarKomponen) {
                    cBoxPilihKomponen.addItem(komponen);
                }
                cBoxPilihKomponen.setEnabled(true);
                jSpinner2.setEnabled(true);
            } else if (String.valueOf(model.getValueAt(selected, 1)).contains("VGA")) {
                daftarKomponen = ServisKomponen.komponenGPU(conn);
                for (String komponen : daftarKomponen) {
                    cBoxPilihKomponen.addItem(komponen);
                }
                cBoxPilihKomponen.setEnabled(true);
                jSpinner2.setEnabled(true);
            } else if (String.valueOf(model.getValueAt(selected, 1)).contains("Processor")) {
                daftarKomponen = ServisKomponen.komponenProcessor(conn);
                for (String komponen : daftarKomponen) {
                    cBoxPilihKomponen.addItem(komponen);
                }
                cBoxPilihKomponen.setEnabled(true);
                jSpinner2.setEnabled(true);
            } else {
                cBoxPilihKomponen.addItem("-");
                cBoxPilihKomponen.setEnabled(false);
                jSpinner2.setEnabled(false);
            }

            setMaksimumNilaiSpinnerServis(conn);

        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTableServisMouseClicked

    private void btnCheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckoutActionPerformed
        // TODO add your handling code here:
        frameKonfirm.setVisible(true);
        frameKonfirm.tampil();
    }//GEN-LAST:event_btnCheckoutActionPerformed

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

                if (! frameKonfirm.cart.daftarBarang.contains(namaBarang)) {
                    frameKonfirm.cart.daftarBarang.add(namaBarang);
                    frameKonfirm.cart.daftarJumlahBarang.add(jumlahBarang);
                    frameKonfirm.cart.daftarHargaBarang.add(hargaBarangInt);
                    frameKonfirm.cart.daftarSubtotalBarang.add(subTotalBarang);
                } else { // kalo user beli barang yg sama
                    int indexOfdaftarJumlahBarang = frameKonfirm.cart.daftarBarang.indexOf(namaBarang);
                    int totalJumlahBarang = frameKonfirm.cart.daftarJumlahBarang.get(indexOfdaftarJumlahBarang) + jumlahBarang;
                    frameKonfirm.cart.daftarJumlahBarang.set(indexOfdaftarJumlahBarang, totalJumlahBarang);

                    int indexOfdaftarHargaBarang = frameKonfirm.cart.daftarBarang.indexOf(namaBarang);
                    frameKonfirm.cart.daftarHargaBarang.set(indexOfdaftarHargaBarang, hargaBarangInt);

                    int indexOfdaftarSubtotalBarang = frameKonfirm.cart.daftarBarang.indexOf(namaBarang);
                    int totalSubtotalBarang = frameKonfirm.cart.daftarSubtotalBarang.get(indexOfdaftarSubtotalBarang) + subTotalBarang;
                    frameKonfirm.cart.daftarSubtotalBarang.set(indexOfdaftarSubtotalBarang, totalSubtotalBarang);
                }

                int hargaTotal = 0;
                for (int i = 0; i < frameKonfirm.cart.daftarSubtotalBarang.size(); i++) {
                    hargaTotal += frameKonfirm.cart.daftarSubtotalBarang.get(i);
                }

                String hargaTotalStr = indonesia.format(hargaTotal);
                txtFieldHarga.setText(hargaTotalStr);

                jSpinner1.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

                tambahPembelian(ToDatabase.connectToDB(), jumlahBarang, namaBarang);

                tampilkanTableDiMain(ToDatabase.connectToDB());

            }
        } catch (ParseException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnCartActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        jSpinner1.setEnabled(true);
        // set spinner agar nilai maksimum tidak melebihi stok
        int selectedRow = jTable1.getSelectedRow();
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        int jumlahMaximum = (Integer) model.getValueAt(selectedRow, 3);
        if ((Integer) model.getValueAt(selectedRow, 3) == 0) {
            JOptionPane.showMessageDialog(this, "Stok kosong!");
            jSpinner1.setModel(new javax.swing.SpinnerNumberModel(0, 0, 0, 1));
        } else {
            jSpinner1.setModel(new javax.swing.SpinnerNumberModel(1, 1, jumlahMaximum, 1));
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void cboxCategoryItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboxCategoryItemStateChanged
        // TODO add your handling code here:
        try {
            // TODO add your handling code here:
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            cari(conn);
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_cboxCategoryItemStateChanged

    private void txtFieldCariCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtFieldCariCaretUpdate
        try {
            // TODO add your handling code here:
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            cari(conn);
        } catch (SQLException ex) {
            Logger.getLogger(MainWindow.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_txtFieldCariCaretUpdate

	public void setMaksimumNilaiSpinnerServis(Connection conn) throws SQLException {
		String nama_komponen = String.valueOf(cBoxPilihKomponen.getSelectedItem());
		String sql = "SELECT PART_STOK FROM stok_komponen WHERE PART_NAMA = '" + nama_komponen + "';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			int jumlahMaximum = (Integer) rs.getObject(1);
			//cek stok
			if (jumlahMaximum != 0) {
				jSpinner2.setModel(new javax.swing.SpinnerNumberModel(1, 1, jumlahMaximum, 1));
			} else {
				jSpinner2.setModel(new javax.swing.SpinnerNumberModel(0, 0, jumlahMaximum, 1));
			}
		}
	}

	public static void main(String args[]) {
		try {
			UIManager.setLookAndFeel(new FlatLightLaf());
		} catch (Exception ex) {
			System.err.println("Failed to initialize LaF");
		}

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new MainWindow().setVisible(true);
			}
		});
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton btnCart;
    public static javax.swing.JButton btnCart1;
    private javax.swing.JButton btnCheckout;
    private javax.swing.JButton btnCheckout1;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnPilih;
    private javax.swing.JButton btnTambahBaru;
    private javax.swing.JComboBox<String> cBoxPilihKomponen;
    public static javax.swing.JComboBox<String> cboxCategory;
    private javax.swing.JLabel iconMouse;
    private javax.swing.JLabel iconMouse1;
    private javax.swing.JLabel iconMouse2;
    private javax.swing.JLabel iconMouse3;
    public static javax.swing.JComboBox<String> jComboBoxNamaCustomer;
    public static javax.swing.JComboBox<String> jComboBoxNamaCustomer2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JSpinner jSpinner2;
    public static javax.swing.JTable jTable1;
    public static javax.swing.JTable jTableCustomer;
    public static javax.swing.JTable jTablePengadaan;
    public static javax.swing.JTable jTableServis;
    private javax.swing.JPanel panelPenjualan;
    private javax.swing.JPanel panelSupplier;
    private javax.swing.JTabbedPane tab;
    private javax.swing.JLabel txtCari;
    private javax.swing.JLabel txtCari1;
    private javax.swing.JLabel txtCari3;
    private javax.swing.JLabel txtCari4;
    public static javax.swing.JTextField txtFieldCari;
    public static javax.swing.JTextField txtFieldCariCustomer;
    public static javax.swing.JTextField txtFieldCariPengadaan;
    public static javax.swing.JTextField txtFieldHarga;
    public static javax.swing.JTextField txtFieldHargaService;
    public static javax.swing.JTextField txtFieldTanggal;
    private javax.swing.JTextField txtFieldTanggalCustomer;
    private javax.swing.JTextField txtFieldTanggalPengadaan;
    private javax.swing.JTextField txtFieldTanggalServis;
    private javax.swing.JLabel txtJumlah;
    private javax.swing.JLabel txtSIComp;
    private javax.swing.JLabel txtSIComp1;
    private javax.swing.JLabel txtSIComp2;
    private javax.swing.JLabel txtSIComp3;
    private javax.swing.JLabel txtTanggal;
    private javax.swing.JLabel txtTanggal1;
    private javax.swing.JLabel txtTanggal2;
    private javax.swing.JLabel txtTanggal3;
    // End of variables declaration//GEN-END:variables
}
