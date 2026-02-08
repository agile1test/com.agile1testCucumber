package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class HooksClass {
@BeforeStep
public void beforeScenario() {
	System.out.println("Before Step Hook");
}

@AfterStep
public void afterScen() {
	System.out.println("after step hook");
}
}
