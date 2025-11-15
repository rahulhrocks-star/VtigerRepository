package GenericUtility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverutility { //whatever we learn in basic selenium will come here
	
	public void maximize(WebDriver driver) {  //since we are not having driver method here so we have to type as WebDriver driver in () in maximize
		
		driver.manage().window().maximize();
	}
	
	public void getSize(WebDriver driver) {
		driver.manage().window().getSize();
	}
	
	public void mouseHover(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
		
	public void DragandDrop(WebDriver driver,WebElement element,WebElement element1) {
		Actions act=new Actions(driver);
		act.dragAndDrop(element, element1).perform();
	}
	
	//Always remember we have to create a object for non static methods
	
	public void clickAndHold(WebDriver driver) {
	
		Actions act=new Actions(driver);
		act.clickAndHold().perform();
		
		
	}
	
	public void selectDropdown(WebElement element, int index) {
		Select s=new Select(element);
		s.selectByIndex(index);
		
	}
	
	public void selectDropdown(WebElement element, String value) {
		Select s=new Select(element);
		s.selectByValue(value);

}
	
	public void selectDropdown(String text,WebElement element) {  // between above method and this method,method overloading is taking place so we need to exchange the parameters position
		Select s=new Select(element);
		s.selectByVisibleText(text);
	}
	
	public void switchToFrame(WebDriver driver, int index) {
		
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver, String nameorId) {
		driver.switchTo().frame(nameorId);
	}
	
	public void switchToFrame(WebDriver driver, WebElement frameElement) {
		driver.switchTo().frame(frameElement);
		
	}
	
	public void switchBackToMainPage(WebDriver driver) {
		
		driver.switchTo().defaultContent();
		
	}
	
	public Alert switchToAlert(WebDriver driver) {
		return driver.switchTo().alert();
		
	}
	
	public void getScreenshot(WebDriver driver) throws IOException {
		Javautility jutil=new Javautility();  //If we scrrnshot.png then the it will override so we have to use timeStamp and timeStamp is in Javautility and since it is a non static to access it we have to create an object and object should be with class name
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp= ts.getScreenshotAs(OutputType.FILE);
	    File perm=new File ("./Screenshots1/"+jutil.getSystemTime()+".png");//once we create object then we have to concatinate
	    FileHandler.copy(temp, perm);
		
		
	}
	
	public void switchToWindow(WebDriver driver, String expUrl) {
		
		Set<String> allWindowIds = driver.getWindowHandles();
		for(String id:allWindowIds) {
			driver.switchTo().window(id);
			if(driver.getCurrentUrl().contains(expUrl)) {
				break;
			}
			}
			
		}
	}
	
