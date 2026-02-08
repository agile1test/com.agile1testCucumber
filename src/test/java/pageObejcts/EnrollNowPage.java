package pageObejcts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EnrollNowPage extends BasePage {

 
	private By inptFNameBy = By.xpath("//input[@name='first_name']");	
	
	private By inptLNameBy = By.xpath("//input[@name='last_name']");
	
	public EnrollNowPage(WebDriver driver) {
		super(driver);
	}
	
	
	
	public WebElement inptFirstName() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(inptFNameBy));
		return driver.findElement(inptFNameBy);
	}
	
	public WebElement inptLastName() {
		return driver.findElement(inptLNameBy);

	}
	
	
	
	public void enterLastName(String lastName) {
		insertData(inptLastName(), lastName);
	}
	
	public void enterFirstName(String firstName) {
		insertData(inptFNameBy, firstName);
	}
	
	
	public void clearFirstName() {
		if(inptFirstName().isDisplayed()) {
			inptFirstName().clear();
		}
		
	}
	
	
	
}
