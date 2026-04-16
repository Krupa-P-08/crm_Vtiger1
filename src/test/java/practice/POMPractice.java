package practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewContactsPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;
import pomClasses.LoginPage;

public class POMPractice {
	
	@FindBy(name="user_name")
	WebElement usernameTF;
	
	public POMPractice(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	

	public static void main(String[] args) throws InterruptedException, IOException {

		SeleniumUtility sutil = new SeleniumUtility();
		PropertiesUtility putil = new PropertiesUtility();
		ExcelUtility eutil = new ExcelUtility();
		
		String URL = putil.getDataFromProperties("url");
		String UN = putil.getDataFromProperties("username");
		String PWD = putil.getDataFromProperties("password");
		
		WebDriver driver = new EdgeDriver();
		sutil.accessApplication(driver, URL);
		sutil.maximizeWindow(driver);
		sutil.implicitWait(driver,10 );
		
		LoginPage login = new LoginPage(driver);
		login.loginToApplication(UN, PWD);
//		
		HomePage hp = new HomePage(driver);
//		hp.signOutOperation(driver);
		
		// hp.ClickOnLeadsMenu();
		hp.ClickOnLeadsMenu();
		
//		LeadsPage lp = new LeadsPage(driver);
//		lp.ClickOnPlus();
		
		ContactsPage Cp = new ContactsPage(driver);
		Cp.ClickOnPlusIcon();
		
//		POMPractice p = new POMPractice(driver);
//		p.usernameTF.sendKeys(UN);
//		Thread.sleep(2000);
//		driver.navigate().refresh();
//		Thread.sleep(2000);
//		p.usernameTF.sendKeys(UN);
		
		
		
		// TODO Auto-generated method stub
		//WebDriver driver = new EdgeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		
//		driver.get("http://localhost:8888/index.php?action=index&module=Home");
//		
//		driver.findElement(By.name("user_name")).sendKeys("admin");
//		
//		driver.navigate().refresh();
//		
//		driver.findElement(By.name("user_name")).sendKeys("admin");
				
//		driver.findElement(By.name("user_name")).sendKeys(UN);
//		Thread.sleep(2000);
//		driver.navigate().refresh();
//		Thread.sleep(2000);
//		driver.findElement(By.name("user_name")).sendKeys(UN);	
		
		HomePage home = new HomePage(driver);
//		home.clickOnLeadMenu();
//		LeadsPage lp = new LeadsPage(driver);
//		lp.clickOnLeadsPlusIcon();
//		String fName = eutil.getDataFromExcel("Leads", 1, 1);
//		String lName = eutil.getDataFromExcel("Leads", 7, 1);
//		String company = eutil.getDataFromExcel("Leads", 7, 2);
//		String title = eutil.getDataFromExcel("Leads", 4, 3);
//		String leadsource = eutil.getDataFromExcel("Leads", 4, 4);
//		String noOfEmp = eutil.getDataFromExcel("Leads", 4, 5);
//		String mobile = eutil.getDataFromExcel("Leads", 7, 3);
//		String email = eutil.getDataFromExcel("Leads", 7, 4);
//		String city = eutil.getDataFromExcel("Leads", 7, 5);
//		String state = eutil.getDataFromExcel("Leads", 7, 6);
//		String country = eutil.getDataFromExcel("Leads", 7, 7);
		
		home.ClickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.ClickOnPlusIcon();
		String fname = eutil.getDataFromExcel("Contacts", 1, 1);
		String lName = eutil.getDataFromExcel("Contacts", 7, 1);
		String title = eutil.getDataFromExcel("Contacts", 7, 2);
		String department = eutil.getDataFromExcel("Contacts", 4, 2);
		String email = eutil.getDataFromExcel("Contacts", 7, 3);
		String mobile = eutil.getDataFromExcel("Contacts", 4, 4);
		String mailingCity = eutil.getDataFromExcel("Contacts", 7, 4);
		String mailingState = eutil.getDataFromExcel("Contacts", 7, 5);
		String mailingCountry = eutil.getDataFromExcel("Contacts", 7, 6);

		CreatingNewContactsPage contactspage = new CreatingNewContactsPage(driver);
		contactspage.createNewContactsPage(lName, title, email, mailingCity, mailingState, mailingCountry);
	}

}
