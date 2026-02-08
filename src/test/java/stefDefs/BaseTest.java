package stefDefs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


import pageObejcts.EnrollNowPage;
import pageObejcts.HomePage;
import pageObejcts.LoginPage;

public class BaseTest {
	static WebDriver driver;
	static HomePage home;
	static EnrollNowPage enroll;
	static LoginPage login;
//	static SoftAssert softAssert;
	
	public static void testSetup(String browser) {
	
	if(browser.equalsIgnoreCase("chrome")) {
		driver= new ChromeDriver();
	}else if(browser.equalsIgnoreCase("firefox")) {
		driver = new FirefoxDriver();
	}
		
	
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	
	
	driver.get("https://agile1test.com/");
	
	
	
	home = new HomePage(driver);
	enroll = new EnrollNowPage(driver);
	login = new LoginPage(driver);

	
	}
	
	
}
