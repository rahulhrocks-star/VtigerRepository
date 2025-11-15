package Vtigercontact;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import GenericUtility.BaseClass;
import GenericUtility.Listenerutility;
import ObjectRepository.HomePage;

@Listeners(Listenerutility.class)

public class TC_VT_021_Test extends BaseClass {
	
	@Test
	
	public void clickOnOrganizations() {
		
		HomePage hp=new HomePage(driver);
		hp.getOrganizationsLink().click();
        Assert.assertTrue(driver.getTitle().contains("Organizations"), "Organozations is displayed");
        test.log(Status.PASS, "Pass");
		
	}
	
	

}
