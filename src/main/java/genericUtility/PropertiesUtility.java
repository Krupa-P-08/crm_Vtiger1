package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * This is an utility class which deals with Properties file
 * @author hp
 * @version 26-3-20
 */
public class PropertiesUtility {

	public String getDataFromProperties(String key) throws IOException {
		
		/**
		 * This is a generic method to fetch data from Properties file
		 * @para key
		 * @return
		 * @throws IOException
		 */
		FileInputStream fis = new FileInputStream(IpathUtility.propertiesPath);
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
		
	}
	
	public void writeDataToProperties(String key, String value, String comment) throws IOException {

		/**
		 * This is a generic method to write data to Properties file
		 * @para key
		 * @return
		 * @throws IOException
		 */
		FileInputStream fis = new FileInputStream(IpathUtility.propertiesPath);
		Properties prop = new Properties();
		prop.load(fis);
		prop.setProperty(key, value);
		FileOutputStream fos = new FileOutputStream(IpathUtility.propertiesPath);
		prop.store(fos, comment);
	}
}