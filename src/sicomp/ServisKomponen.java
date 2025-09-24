package sicomp;

import javax.swing.JComboBox;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ASUS
 */
public class ServisKomponen extends JComboBox {

	public void daftarKomponen(Connection conn) throws SQLException {
		ArrayList<String> daftarRAM = komponenRAM(conn);
		for (String komponen : daftarRAM) {
			addItem(komponen);
		}
	}

	public static ArrayList<String> komponenRAM(Connection conn) throws SQLException {
		ArrayList<String> daftarRAM = new ArrayList<>();
		String sql = "SELECT PART_NAMA from stok_komponen WHERE PART_KATEGORI = 'RAM';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		while (rs.next()) {
			daftarRAM.add(String.valueOf(rs.getObject(1)));
		}
		return daftarRAM;
	}

	public static ArrayList<String> komponenGPU(Connection conn) throws SQLException {
		ArrayList<String> daftarGPU = new ArrayList<>();
		String sql = "SELECT PART_NAMA from stok_komponen WHERE PART_KATEGORI = 'GPU';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		while (rs.next()) {
			daftarGPU.add(String.valueOf(rs.getObject(1)));
		}
		return daftarGPU;
	}

	public static ArrayList<String> komponenProcessor(Connection conn) throws SQLException {
		ArrayList<String> daftarProcessor = new ArrayList<>();
		String sql = "SELECT PART_NAMA from stok_komponen WHERE PART_KATEGORI = 'Processor';";
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery(sql);
		while (rs.next()) {
			daftarProcessor.add(String.valueOf(rs.getObject(1)));
		}
		return daftarProcessor;
	}
}
