package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import genericUtility.PropertiesUtility;

public class WritingDataToPropertiesFile {

	public static void main(String[] args) throws IOException {

//		FileInputStream fis = new FileInputStream("E:\\Qspiders\\TestData.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		prop.setProperty("mobile", "987654321");
//		FileOutputStream fos = new FileOutputStream("E:\\\\Qspiders\\\\TestData.properties");
//		prop.store(fos, "mobile number updates");
		PropertiesUtility putil = new PropertiesUtility();
		putil.writeDataToProperties("name", "Shylu", "name is updated");
	}

}