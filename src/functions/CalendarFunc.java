package functions;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.text.ParseException;

public class CalendarFunc {

	public static String dateAfter(String dateBefore, int amount) {

		// create instance of the SimpleDateFormat that matches the given date  
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		//create instance of the Calendar class and set the date to the given date  
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(sdf.parse(dateBefore));
		} catch (ParseException e) {
			e.printStackTrace();
		}

		// use add() method to add the days to the given date  
		cal.add(Calendar.DAY_OF_MONTH, amount);
		String dateAfter = sdf.format(cal.getTime());

		return dateAfter;
	}
}
