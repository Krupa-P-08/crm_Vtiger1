package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactsPage {
	
	@FindBy(name = "firstname")
	private WebElement firstnameTextField;
	
	@FindBy(name = "lastname")
	private WebElement lastnameTextField;
	
	@FindBy(name = "title")
	private WebElement titleTextField;
	
	@FindBy(name = "department")
	private WebElement departmentTextField;
	
	@FindBy(name = "email")
	private WebElement emailTextField;
	
	@FindBy(name = "mobile")
	private WebElement mobileTextField;
	
	@FindBy(name = "mailingcity")
	private WebElement mailingcityTextField;
	
	@FindBy(name = "mailingstate")
	private WebElement mailingstateTextField;
	
	@FindBy(name = "mailingcountry")
	private WebElement mailingcountryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstnameTextField() {
		return firstnameTextField;
	}

	public WebElement getLastnameTextField() {
		return lastnameTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getDepartmentTextField() {
		return departmentTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getMailingcityTextField() {
		return mailingcityTextField;
	}

	public WebElement getMailingstateTextField() {
		return mailingstateTextField;
	}

	public WebElement getMailingcountryTextField() {
		return mailingcountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	/**
	 * This is a business library to create new contacts
	 * @param fName
	 * @param lName
	 * @param title
	 */
	public void createNewContactsPage(String fName, String lName, String title) {
		getFirstnameTextField().sendKeys(fName);
		getLastnameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new contacts
	 * @param lName
	 * @param department
	 * @param email
	 * @param mobile
	 */
	public void createNewContactsPage(String lName, String department, String email, String mobile) {
		getLastnameTextField().sendKeys(lName);
		getDepartmentTextField().sendKeys(department);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new contacts
	 * @param lName
	 * @param title
	 * @param email
	 * @param mailingCity
	 * @param mailingState
	 * @param mailingCountry
	 */
	public void createNewContactsPage(String lName, String title, String email, String mailingCity, String mailingState, String mailingCountry) {
		getLastnameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getEmailTextField().sendKeys(email);
		getMailingcityTextField().sendKeys(mailingCity);
		getMailingstateTextField().sendKeys(mailingState);
		getMailingcountryTextField().sendKeys(mailingCountry);
		getSaveButton().click();
	}

}