package stepDefinations;

import io.cucumber.java.en.When;
import sharedData.ShareValue;

public class ShareStepB {
	@When("variable comes here second")
	public void variable_comes_here_second() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println(ShareValue.getCompanyName());
	}
}
