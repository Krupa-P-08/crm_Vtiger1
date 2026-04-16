package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is a POM class for Contacts web Page
 * @author
 * @version 26-03.27
 */
public class ContactsPage {
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement plusIcon;
	
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getPlusIcon() {
		return plusIcon;
	}
	
	public void ClickOnPlusIcon() {
		getPlusIcon().click();
	}

}
