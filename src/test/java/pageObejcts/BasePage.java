package pageObejcts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	static WebDriver driver;
	static WebDriverWait wait;
	//implicit wait
	public BasePage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	
	
	public static void insertData(WebElement element,String data) {
		
		wait.until(ExpectedConditions.visibilityOf(element));
		if(element.isDisplayed()) {
			element.sendKeys(data);
			
		}
		else {
			System.out.println("field not visible");
		}
	}
public static void insertData(By by,String data) {
		WebElement e = driver.findElement(by);
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		if(e.isDisplayed()) {
			e.sendKeys(data);
			
		}
		else {
			System.out.println("field not visible");
		}
	}


public static void clickOnElement(By by) {
	WebElement e = driver.findElement(by);
	wait.until(ExpectedConditions.elementToBeClickable(by));
	if(e.isDisplayed()) {
		e.click();
		
	}
	else {
		System.out.println("field not visible");
	}
}



	
	
}
