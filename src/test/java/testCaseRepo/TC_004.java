package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.ContactsPage;
import pomClasses.CreatingNewContactsPage;
import pomClasses.HomePage;

public class TC_004 extends BaseClass{
	@Test
	public void CON_001() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.ClickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.ClickOnPlusIcon();
		String fname = eutil.getDataFromExcel("Contacts",1,1);
		String lname = eutil.getDataFromExcel("Contacts",1,2);
		String title = eutil.getDataFromExcel("Contacts",1,3);
		CreatingNewContactsPage cncp = new CreatingNewContactsPage(driver);
		cncp.createNewContactsPage(fname, lname, title);
	}

}
