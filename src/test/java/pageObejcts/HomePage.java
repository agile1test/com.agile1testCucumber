package pageObejcts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage {

	WebDriver driver;//driver = driver(testClass)
						//dri = driver(testClass Driver)
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public WebElement lnkEnroll() {
	
		return driver.findElement(By.partialLinkText("Enroll Now"));
	}
	
	public void clickEnroll() {
		if(lnkEnroll().isDisplayed()) {
			lnkEnroll().click();
		}
		else {
			System.out.println("Link Not Displayed");
		}
	}
	
	
	public WebElement lnkSignIn() {
		return driver.findElement(By.partialLinkText("Sign In"));
	}
	public void clickSignIn() {
		if(lnkSignIn().isDisplayed()) {
			lnkSignIn().click();
		}
		else {
			System.out.println("Link Not displayed");
		}
	}
	
	
	
}
