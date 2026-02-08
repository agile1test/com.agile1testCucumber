package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "C:\\Users\\Admin\\eclipse-workspace-october\\com.agile1testCucumber\\src\\test\\resources\\featureFiles",
		glue = {"stefDefs","hooks"},
		plugin = {"pretty","html:reports/smokeReport.html"},
		tags = "@smoke",
		dryRun = false,
		monochrome = true
		)



public class TestRunner extends AbstractTestNGCucumberTests {

}
