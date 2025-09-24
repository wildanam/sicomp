package functions;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JComboBox;
import sicomp.MainWindow;
import sicomp.ToDatabase;

public class ComboBoxItems {
	
	public static void isiComboBox() throws SQLException {
		ArrayList<String> daftarKomponen = ToDatabase.getAllNamaCustomer(ToDatabase.connectToDB());
		for (String komponen : daftarKomponen) {
			MainWindow.jComboBoxNamaCustomer.addItem(komponen);
			MainWindow.jComboBoxNamaCustomer2.addItem(komponen);
		}
	}

	public static void refreshIsiComboBox() throws SQLException {
		MainWindow.jComboBoxNamaCustomer.removeAllItems();
		MainWindow.jComboBoxNamaCustomer2.removeAllItems();
		isiComboBox();
	}
}
