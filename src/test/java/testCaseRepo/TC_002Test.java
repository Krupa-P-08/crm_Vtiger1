package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import pomClasses.CreatingNewLeadPage;
import pomClasses.HomePage;
import pomClasses.LeadsPage;

public class TC_002Test  extends BaseClass{
	@Test
	public void LE_002() throws EncryptedDocumentException, IOException{
		HomePage hp = new HomePage(driver);
		hp.ClickOnLeadsMenu();
		
		LeadsPage lp = new LeadsPage(driver);
		lp.ClickOnPlus();
		
		String lname = eutil.getDataFromExcel("Leads", 4, 1);
		String company = eutil.getDataFromExcel("Leads", 4, 2);
		String title = eutil.getDataFromExcel("Leads", 4, 3);
		String leadSource = eutil.getDataFromExcel("Leads", 4, 4);
		String noOfEmp = eutil.getDataFromExcel("Leads", 4, 5);
		
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLeadPage(lname, company, title ,leadSource,noOfEmp );
	}
}
