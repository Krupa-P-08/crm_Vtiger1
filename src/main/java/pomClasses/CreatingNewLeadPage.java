package pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewLeadPage {

	@FindBy(name = "firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name = "lastname")
	private WebElement lastNameTextField;
	
	@FindBy(name = "company")
	private WebElement companyTextField;
	
	@FindBy(name = "designation")
	private WebElement TitleTextField;
	
	@FindBy(name = "leadsource")
	private WebElement leadsourceDropdown;
	
	@FindBy(name = "noofemployees")
	private WebElement noOfEmployeesTextField;
	
	@FindBy(name = "mobile")
	private WebElement mobileTextField;
	
	@FindBy(name = "firstname")
	private WebElement emailTextField;
	
	@FindBy(name = "city")
	private WebElement cityTextField;
	
	@FindBy(name = "state")
	private WebElement stateTextField;
	
	@FindBy(name = "country")
	private WebElement countryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	

	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}


	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}


	public WebElement getCompanyTextField() {
		return companyTextField;
	}


	public WebElement getTitleTextField() {
		return TitleTextField;
	}


	public WebElement getLeadsourceDropdown() {
		return leadsourceDropdown;
	}


	public WebElement getNoOfEmployeesTextField() {
		return noOfEmployeesTextField;
	}


	public WebElement getMobileTextField() {
		return mobileTextField;
	}


	public WebElement getEmailTextField() {
		return emailTextField;
	}


	public WebElement getCityTextField() {
		return cityTextField;
	}


	public WebElement getStateTextField() {
		return stateTextField;
	}


	public WebElement getCountryTextField() {
		return countryTextField;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}

	
	/**
	 * This is a business library to create new lead 
	 * @param fName
	 * @param lName
	 * @param company
	 */
	public void createNewLeadPage(String fName, String lName, String company) {
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new lead 
	 * @param lName
	 * @param company
	 * @param title
	 * @param leadSource
	 * @param NoOfemployee
	 */
	public void createNewLeadPage(String lName, String company, String title, String leadSource, String NoOfemployee) {
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		new SeleniumUtility().selectOptionByValue(leadsourceDropdown,leadSource);
		getNoOfEmployeesTextField().sendKeys(NoOfemployee);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new lead 
	 * @param lName
	 * @param company
	 * @param mobile
	 * @param email
	 * @param city
	 * @param state
	 * @param country
	 */
	public void createNewLeadPage(String lName, String company, String mobile, String email, String city, String state, String country) {
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getMobileTextField().sendKeys(mobile);
		getEmailTextField().sendKeys(email);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getCountryTextField().sendKeys(company);
		getSaveButton().click();
	}
}