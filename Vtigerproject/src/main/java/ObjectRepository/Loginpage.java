package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	//Vtiger
	
	@FindBy(name="user_name")
	private WebElement VtigerUN;
	
	@FindBy(name="user_password")
	private WebElement Vtigerpassword;
	
	@FindBy(id="submitButton")
	private WebElement VtigerSB;
	
	public Loginpage(WebDriver driver) {  //Constructor to initialise the data
		PageFactory.initElements(driver, this);//init to initialse the elements
	}
	
	//vtiger

	public WebElement getVtigerUN() {
		return VtigerUN;
	}

	public WebElement getVtigerpassword() {
		return Vtigerpassword;
	}

	public WebElement getVtigerSB() {
		return VtigerSB;
	}
	
	
	

   
	
	

}
