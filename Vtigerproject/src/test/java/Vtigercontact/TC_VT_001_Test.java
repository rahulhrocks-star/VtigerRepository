package Vtigercontact;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import GenericUtility.BaseClass;
import GenericUtility.Listenerutility;
import ObjectRepository.HomePage;

@Listeners(Listenerutility.class)

public class TC_VT_001_Test extends BaseClass {
	
	@Test
	
	public void clickOncontacts() {
		
		HomePage hp=new HomePage(driver);
		hp.getContacts().click();
        Assert.assertTrue(driver.getTitle().contains("Contacts"), "Contacts page is not displayed");
        test.log(Status.PASS, "Contacts page is displayed");
	}
	
	

}
