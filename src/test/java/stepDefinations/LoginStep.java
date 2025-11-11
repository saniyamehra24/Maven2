package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep {
	@Given("user is on the home screenAnd account is already created")
	public void user_is_on_the_home_screen_and_account_is_already_created() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("***Given1***");
	}

	@When("correct username is entered")
	public void correct_username_is_entered() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("***Whenn1***");
	}

	@When("correct password is entered")
	public void correct_password_is_entered() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("***Given1***");
	}

	@Then("user is successfully logged in")
	public void user_is_successfully_logged_in() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("***Thenn1***");
	    
	}
}
