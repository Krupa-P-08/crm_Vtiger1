package practice;

import genericUtility.JavaUtility;

public class JavaUtilityParctice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaUtility jutil = new JavaUtility();
		String DateTimestamp = jutil.getCalendarDeatils("dd-MM-YYYY  hh-mm-ss");
		String Datestamp = jutil.getCalendarDeatils("dd-MM-YYYY");
		int num1 = jutil.getRandomNumbers(1000);
		int num2 = jutil.getRandomNumbers(10);
		System.out.println(DateTimestamp);
		System.out.println(Datestamp);
		System.out.println(num1);
		System.out.println(num2);
		
	}

}
