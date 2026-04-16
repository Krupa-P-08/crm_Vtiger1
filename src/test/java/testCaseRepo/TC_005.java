package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewContactsPage;
import pomClasses.HomePage;

public class TC_005 extends BaseClass{
	@Test
	public void CON_002() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.ClickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.ClickOnPlusIcon();
		String lname = eutil.getDataFromExcel("Contacts", 4, 1);
		String dept = eutil.getDataFromExcel("Contacts", 4, 2);
		String email = eutil.getDataFromExcel("Contacts", 4, 3);
		String mobile = eutil.getDataFromExcel("Contacts", 4, 4);
		CreatingNewContactsPage cncp = new CreatingNewContactsPage(driver);
		cncp.createNewContactsPage(lname, dept , email , mobile);
	}
}
