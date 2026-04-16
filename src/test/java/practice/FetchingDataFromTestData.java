package practice;

import java.awt.RenderingHints.Key;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromTestData {

	public static void main(String[] args) throws IOException {
		
//		FileInputStream fis = new FileInputStream("E:\\Qspiders\\TestData.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		String URL = prop.getProperty("url");
//		String UN = prop.getProperty("Username");
//		String PW = prop.getProperty("Password");
		PropertiesUtility putil = new PropertiesUtility();
		String URL = putil.getDataFromProperties("url");
		String UN = putil.getDataFromProperties("username");
		String PW = putil.getDataFromProperties("password");
		
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PW);
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.name("username")).sendKeys(UN, Keys.TAB, PW, Keys.ENTER);
//		driver.findElement(By.name("password")).sendKeys(PW);;
//		driver.findElement(By.xpath("//button[@type='submit']")).click();

	}

}