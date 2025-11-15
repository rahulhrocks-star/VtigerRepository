package Vtigercontact;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import GenericUtility.BaseClass;
import GenericUtility.Listenerutility;
import ObjectRepository.CreateContact;
import ObjectRepository.HomePage;

@Listeners(Listenerutility.class)

public class TC_VT_031_Test extends BaseClass {
	
	@Test
	
	public void contacts() throws EncryptedDocumentException, IOException {
		
		
		HomePage hp=new HomePage(driver);
		hp.getContacts().click();
        Assert.assertTrue(driver.getTitle().contains("Contacts"), "Contacts page is not displayed");
        test.log(Status.PASS, "Contacts page is displayed");
        
        CreateContact cp= new CreateContact(driver);
        cp.getContactsimg().click();
        cp.getFirstname().sendKeys(Eutil.getStringDataFromExcel("Sheet1", 1, 0));
        cp.getLastname().sendKeys(Eutil.getStringDataFromExcel("Sheet1", 1, 1));
        cp.getSave().click();
        //Assert.asserttrue(cp.getHeaderText().isDisplayed()); create a xpath in cp to checke wehather header displayed or not
        //test.log(status.PASS,"displayed")
        
		
		
	}

}
