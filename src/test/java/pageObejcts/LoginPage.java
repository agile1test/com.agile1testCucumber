package pageObejcts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
WebDriver driver;

private By inptEmailBy = By.xpath("//input[@id='email']");
private By inptPasswordBy = By.xpath("//input[@id='password']");
private By btnLoginBy = By.xpath("//button[@type='submit']");

public LoginPage(WebDriver driver) {
	super(driver);
}

public void insertEmail(String email) {
	insertData(inptEmailBy, email);
}
public void insertPass(String password) {
	insertData(inptPasswordBy, password);
}

public void clickBtnLogin() {
	clickOnElement(btnLoginBy);
}



}
