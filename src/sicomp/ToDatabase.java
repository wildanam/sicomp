package sicomp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import static sicomp.MainWindow.indonesia;

public class ToDatabase {
	public static final String URL = "jdbc:mariadb://localhost:3306/tokopc_db";
	public static final String USERNAME = "root";
	public static final String PASSWORD = "";

	public static Connection connectToDB() throws SQLException {
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}

	//=====================================================================
	//======================== TABEL STOK_KOMPONEN ========================
	//=====================================================================
	public static int getStokKomponen(Connection conn, String namaKomponen) throws SQLException {
		String sql = "SELECT PART_STOK FROM stok_komponen WHERE PART_NAMA = '" + namaKomponen + "';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		int stok = 0;

		while (rs.next()) {
			stok = (int) rs.getObject(1);
		}

		return stok;
	}

	public static int getHargaJual(Connection conn, String namaKomponen) throws SQLException {
		String sql = "SELECT PART_HARGAJUAL FROM stok_komponen WHERE PART_NAMA = '" + namaKomponen + "';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		int hargaJual = 0;

		while (rs.next()) {
			hargaJual = (int) rs.getObject(1);
		}

		return hargaJual;
	}

	public static int getJumlahStok(Connection conn, String namaKomponen) {
		try {
			int stok = 0;
			String sql = "SELECT PART_STOK from stok_komponen WHERE PART_NAMA = '" + namaKomponen + "';";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				stok = (int) rs.getObject(1);
				System.out.println(stok);
			}
			return stok;
		} catch (SQLException ex) {
			Logger.getLogger(FrameKonfirmasiPenjualan.class.getName()).log(Level.SEVERE, null, ex);
			return -1;
		}
	}

	// mendapatkan nama barang
	public static int getIDBarang(Connection conn, String namaBarang) {
		try {
			int partID = 0;
			String sql = "SELECT PART_ID FROM stok_komponen WHERE PART_NAMA = '" + namaBarang + "';";
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				partID = (int) rs.getObject(1);
				System.out.println(namaBarang);
				System.out.println(partID);
			}
			return partID;
		} catch (SQLException ex) {
			Logger.getLogger(ToDatabase.class.getName()).log(Level.SEVERE, null, ex);
			return -1;
		}
	}

	//====================================================================
	//========================== TABEL SUPPLIER ==========================
	//====================================================================
	// menampilkan tabel supplier
	public static void tampilSupplier(Connection conn) throws SQLException {
		String sql = "SELECT * FROM supplier";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) MainWindow.jTablePengadaan.getModel();
		model.setRowCount(0);
		Object[] baris = new Object[4];

		while (rs.next()) {
			baris[0] = rs.getObject(1);
			baris[1] = rs.getObject(2);
			baris[2] = rs.getObject(3);
			baris[3] = rs.getObject(4);
			model.addRow(baris);
		}
	}

	public static void cariSupplier(Connection conn) throws SQLException {
		String input = MainWindow.txtFieldCariPengadaan.getText();
		String sql = "SELECT SUPP_ID, SUPP_NAMA, SUPP_TELEPON, SUPP_ALAMAT "
				+ "FROM supplier "
				+ "WHERE SUPP_NAMA LIKE '%" + input + "%';";
		if (input.equals("")) {
			 sql = "SELECT SUPP_ID, SUPP_NAMA, SUPP_TELEPON, SUPP_ALAMAT "
					+ "FROM supplier ";
		}

		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) MainWindow.jTablePengadaan.getModel();
		model.setRowCount(0);
		Object[] baris = new Object[4];

		while (rs.next()) {
			baris[0] = rs.getObject(1);
			baris[1] = rs.getObject(2);
			baris[2] = rs.getObject(3);
			baris[3] = rs.getObject(4);
			model.addRow(baris);
		}
	}

	// menampilkan detail supplier
	public static void tampilDetailSupplier(Connection conn, int idSupplier) throws SQLException {
		String sql = "SELECT PART_ID, PART_NAMA, PART_KATEGORI, PART_STOK, PART_HARGABELI FROM stok_komponen "
				+ "WHERE PART_ID IN (SELECT PART_ID FROM mengirim_komponen "
				+ "WHERE SUPP_ID = " + idSupplier + ");";	
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) FramePengadaan.jTable1.getModel();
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

	//====================================================================
	//========================== TABEL CUSTOMER ==========================
	//====================================================================
	// menampilkan tabel customer
	public static void tampilCustomer(Connection conn) throws SQLException {
		String sql = "SELECT * FROM customer";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) MainWindow.jTableCustomer.getModel();
		model.setRowCount(0);
		Object[] baris = new Object[3];

		while (rs.next()) {
			baris[0] = rs.getObject(1);
			baris[1] = rs.getObject(2);
			baris[2] = rs.getObject(3);
			model.addRow(baris);
		}
	}

	public static void cariCustomer(Connection conn) throws SQLException {
		String input = MainWindow.txtFieldCariCustomer.getText();
		String sql = "SELECT CUST_ID, CUST_NAMA, CUST_TELEPON "
				+ "FROM customer "
				+ "WHERE CUST_NAMA LIKE '%" + input + "%';";
		if (input.equals("")) {
		       sql = "SELECT CUST_ID, CUST_NAMA, CUST_TELEPON "
					+ "FROM customer;";
		}

		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		DefaultTableModel model = (DefaultTableModel) MainWindow.jTableCustomer.getModel();
		model.setRowCount(0);
		Object[] baris = new Object[3];

		while (rs.next()) {
			baris[0] = rs.getObject(1);
			baris[1] = rs.getObject(2);
			baris[2] = rs.getObject(3);
			model.addRow(baris);
		}
	}
	
	// menghapus row di table customer
	public static int hapusDataCustomer(Connection conn, int customer_id) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("DELETE FROM customer WHERE CUST_ID = ?");
		pst.setInt(1, customer_id);
		return pst.executeUpdate();
	}

	// menambah data ke table customer
	public static int masukkanDataCustomer(Connection conn, String namaCustomer, String noTlpCustomer) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("INSERT INTO customer (CUST_NAMA, CUST_TELEPON) "
				+ "VALUES "
				+ "(?, ?);");
		pst.setString(1, namaCustomer);
		pst.setString(2, noTlpCustomer);
		return pst.executeUpdate();
	}

	// update data customer
	public static int updateDataCustomer(Connection conn, int customerID, String namaCustomer, String noTlpCustomer) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("UPDATE customer "
				+ "SET CUST_NAMA = ?, CUST_TELEPON = ? "
				+ "WHERE CUST_ID = ?");
		pst.setString(1, namaCustomer);
		pst.setString(2, noTlpCustomer);
		pst.setInt(3, customerID);
		return pst.executeUpdate();
	}

	// mengambil id customer berdasarkan nama
	public static int getCustomerID(Connection conn, String namaCustomer) throws SQLException {
		int id = 0;

		String sql = "SELECT CUST_ID FROM customer WHERE CUST_NAMA = '" + namaCustomer + "';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			id = (int) rs.getObject(1);
		}

		return id;
	}


	// mengambil nama customer
	public static String getNamaCustomer(Connection conn, int id) throws SQLException {
		String namaCustomer = null;

		String sql = "SELECT CUST_NAMA FROM customer WHERE CUST_ID = " + id + ";";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			namaCustomer = String.valueOf(rs.getObject(1));
		}

		// close biar ga banyak connection
		conn.close();
		st.close();
		rs.close();

		return namaCustomer;
	}

	// mengambil semua nama customer
	public static ArrayList<String> getAllNamaCustomer(Connection conn) throws SQLException {
		ArrayList<String> namaCustomer = new ArrayList<>();

		String sql = "SELECT CUST_NAMA FROM customer;";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			namaCustomer.add(String.valueOf(rs.getObject(1)));
		}

		return namaCustomer;
	}


	// mengambil no tlp customer
	public static String getTlpCustomer(Connection conn, int id) throws SQLException {
		String tlpCustomer = null;

		String sql = "SELECT CUST_TELEPON FROM customer WHERE CUST_ID = " + id + ";";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		while (rs.next()) {
			tlpCustomer = String.valueOf(rs.getObject(1));
		}

		// close biar ga banyak connection
		conn.close();
		st.close();
		rs.close();

		return tlpCustomer;
	}

	//============================================================================
	//========================== TABEL MENJUAL_KOMPONEN ==========================
	//============================================================================
	// manambah data ke table
	public static int masukkanDataMenjualKomponen(Connection conn, int fakturID, int partID, int partJumlah) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("INSERT INTO menjual_komponen (FAKTURB_ID, PART_ID, PART_JUMLAH) "
				+ "VALUES "
				+ "(?, ?, ?)");
		pst.setInt(1, fakturID);
		pst.setInt(2, partID);
		pst.setInt(3, partJumlah);
		return pst.executeUpdate();
	}

	//==============================================================================
	//========================== TABEL TRANSAKSI_KOMPONEN ==========================
	//==============================================================================
	// manambah data ke table
	public static int masukkanDataTransaksiKomponen(Connection conn, int custID, java.sql.Date tanggalBeli, int totalHarga, java.sql.Date tanggalGaransi) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("INSERT INTO transaksi_komponen (CUST_ID, FAKTURB_TANGGAL, FAKTURB_TOTALHARGA, FAKTURB_TANGGALGARANSI) "
				+ "VALUES "
				+ "(?, ?, ?, ?)");
		pst.setInt(1, custID);
		pst.setDate(2, tanggalBeli);
		pst.setInt(3, totalHarga);
		pst.setDate(4, tanggalGaransi);
		return pst.executeUpdate();
	}
	
	// ambil faktur id paling baru buat dimasukin ke tabel menjual_komponen
	public static int ambilFakturIDTerbaru(Connection conn) throws SQLException {
		String sql = "SELECT FAKTURB_ID FROM transaksi_komponen";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		
		int fakturID = 0;

		while (rs.next()) {
			fakturID = (int) rs.getObject(1);
		}

		return fakturID;
	}

	//========================================================================
	//========================== TABEL SERVIS ==========================
	//========================================================================
	// ambil servis ID
	public static int ambilServisID(Connection conn, String namaServis) throws SQLException {
		String sql = "SELECT SERVIS_ID FROM servis WHERE SERVIS_NAMA = '" + namaServis + "'";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);

		int servisID = 0;
		while (rs.next()) {
			servisID = (int) rs.getObject(1);
		}

		return servisID;
	}

	//========================================================================
	//========================== TABEL MENJUAL_JASA ==========================
	//========================================================================
	// manambah data ke table
	public static int masukkanDataMenjualJasa(Connection conn, int fakturID, int servisID, int partID, int partJumlah) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("INSERT INTO menjual_jasa (FAKTURS_ID, SERVIS_ID, PART_ID, PART_JUMLAH) "
				+ "VALUES "
				+ "(?, ?, ?, ?)");
		pst.setInt(1, fakturID);
		pst.setInt(2, servisID);
		pst.setInt(3, partID);
		pst.setInt(4, partJumlah);
		return pst.executeUpdate();
	}

	//===================================================================================
	//========================== TABEL TRANSAKSI_JASA_Servis ==========================
	//===================================================================================
	// manambah data ke table
	public static int masukkanDataTransaksiJasaServis(Connection conn, int custID, java.sql.Date tanggalServis, int totalHarga, java.sql.Date tanggalGaransi) throws SQLException {
		PreparedStatement pst = conn.prepareStatement("INSERT INTO transaksi_jasa_servis (CUST_ID, FAKTURS_TANGGAL, FAKTURS_TOTALHARGA, FAKTURS_TANGGALGARANSI) "
				+ "VALUES "
				+ "(?, ?, ?, ?)");
		pst.setInt(1, custID);
		pst.setDate(2, tanggalServis);
		pst.setInt(3, totalHarga);
		pst.setDate(4, tanggalGaransi);
		return pst.executeUpdate();
	}

	// ambil faktur id paling baru buat dimasukin ke tabel menjual_komponen
	public static int ambilFakturIDJasaTerbaru(Connection conn) throws SQLException {
		String sql = "SELECT FAKTURS_ID FROM transaksi_jasa_servis";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		
		int fakturID = 0;

		while (rs.next()) {
			fakturID = (int) rs.getObject(1);
		}

		return fakturID;
	}
}
