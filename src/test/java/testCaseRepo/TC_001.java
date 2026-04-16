package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

@Listeners(genericUtility.ListenersImplementation.class)
public class TC_001 extends BaseClass {

	int i=1;
	@Test(groups = {"Regression", "System"},retryAnalyzer = genericUtility.RetryAnalyzerImplementation.class)
	public void LE__001() throws EncryptedDocumentException, IOException {
		
		HomePage hp = new HomePage(driver);
		hp.ClickOnContactsMenu();
		
		if(i<=1) {
			i++;
			Assert.fail();
		}
		LeadsPage lp = new LeadsPage(driver);
		lp.ClickOnPlus();
		
		String fname = eutil.getDataFromExcel("Leads", 1, 1);
		String lname = eutil.getDataFromExcel("Leads", 1, 2);
		String company = eutil.getDataFromExcel("Leads", 1, 3);
		
		CreatingNewLeadPage lead = new CreatingNewLeadPage(driver);
		lead.createNewLeadPage(fname, lname, company);
		
		
	}

}