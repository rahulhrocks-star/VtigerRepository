package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContact {
	
	@FindBy(xpath="//img[contains(@src,'3Add')]")
	private WebElement contactsimg;
	
	@FindBy(name="firstname")
	private WebElement firstname;
	
	@FindBy(name="lastname")
	private WebElement lastname;
	
	@FindBy(name="button")
	private WebElement Save;
	
	public CreateContact(WebDriver driver) {  //Constructor to initialise the data
		PageFactory.initElements(driver, this);//init to initialse the elements
	}

	public WebElement getContactsimg() {
		return contactsimg;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getSave() {
		return Save;
	}
	
	
	
	

}
