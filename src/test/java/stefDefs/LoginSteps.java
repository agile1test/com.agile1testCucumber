package stefDefs;

import io.cucumber.java.en.*;

public class LoginSteps extends BaseTest {
	
	@Given("User is in the login page")
	public void userInLoginPage() {
		testSetup("chrome");
		home.clickSignIn();
	}
	@When("user inserts valid email")
	public void userInsertEmail() {
		login.insertEmail("valid@remail.com");
	}
	
	@When("user inserts invalid email")
	public void userInsertInvalidEmail() {
		login.insertEmail("invalid@email.com");
	}
	
	@When("user insert password")
	public void user_insert_password() {
	    
	}

	@When("user clicks on Login button")
	public void user_clicks_on_login_button() {
	    
	}

	@Then("user should be navigated to the dashboard")
	public void user_should_be_navigated_to_the_dashboard() {
	    
	}
	
	@When("user inserts valid {string}")
	public void user_inserts_valid(String email) {
		login.insertEmail(email);
	}
	
	
}
