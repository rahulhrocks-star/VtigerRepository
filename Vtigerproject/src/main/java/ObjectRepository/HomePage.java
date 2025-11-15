package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(linkText="Organizations")
	private WebElement organizationsLink;
	
	@FindBy(linkText="Contacts")
	private WebElement contacts;
	
	@FindBy(xpath="//img[contains(@src,'user')]")
	private WebElement profileicon;
	
	@FindBy(linkText="Sign Out")
	private WebElement Signout;
	
	public HomePage(WebDriver driver) {  //Constructor to initialise the data
		PageFactory.initElements(driver, this);//init to initialse the elements
	}

	public WebElement getOrganizationsLink() {
		return organizationsLink;
	}

	public WebElement getContacts() {
		return contacts;
	}

	public WebElement getProfileicon() {
		return profileicon;
	}

	public WebElement getSignout() {
		return Signout;
	}
	
	

}
