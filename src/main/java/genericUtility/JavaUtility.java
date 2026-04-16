package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * This is an utility class which stores the functionality from java library
 */

public class JavaUtility {
	/**
	 * This is a generic method to fetch calendar details
	 * @param pattern
	 * @return
	 */
	public String getCalendarDeatils(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		String value = sdf.format(d);
		return value;	
	}
	/**
	 * This is the generic method to generate random number
	 */
	public int getRandomNumbers(int bound) {
		Random r = new Random();
		int num = r.nextInt(bound);
		return num;
		
	}
}
