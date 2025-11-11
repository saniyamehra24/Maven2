package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import sharedData.ShareValue;

public class ShareStepa {
	@Given("variable comes here first")
	public void variable_comes_here_first() {
	    // Write code here that turns the phrase above into concrete actions
		ShareValue.setObj("Coforge");
		System.out.println("INITIAL VALUE"+ShareValue.getCompanyName());
		ShareValue.setObj("Google");


	}

}