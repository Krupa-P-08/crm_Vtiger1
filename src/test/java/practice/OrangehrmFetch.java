package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangehrmFetch {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("C:\\Users\\hp\\OneDrive\\Desktop\\Selenium\\TestData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("Username");
		String PWS = prop.getProperty("Password");
		System.out.println(UN);
		System.out.println(URL);
		System.out.println(PWS);
		WebDriver driver = new ChromeDriver();
		driver.get(URL);
		driver.findElement(By.name("username")).sendKeys(UN);
		driver.findElement(By.name("password")).sendKeys(PWS);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

}
