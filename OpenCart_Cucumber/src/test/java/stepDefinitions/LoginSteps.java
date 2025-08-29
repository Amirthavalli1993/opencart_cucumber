package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class LoginSteps 
{
	WebDriver driver;
	HomePage hp;
	LoginPage lp;
	MyAccountPage myacc;
	
	@Given("the user is on login page")
	public void the_user_is_on_login_page() 
	{
		BaseClass.getLogger().info("the user is on login page..");
		hp=new HomePage(BaseClass.getDriver());
		hp.clickMyAccount();
		hp.clickLogin();
	}

	@When("User enters valid username {string} and password {string}")
	public void user_enters_valid_username_and_password(String username, String password) 
	{
		BaseClass.getLogger().info("Entering email id and password..");
		lp=new LoginPage(BaseClass.getDriver());
		lp.setEmailAddress(username);
		lp.setPassword(password);
	}

	@When("the user clicks login button")
	public void the_user_clicks_login_button() 
	{
		BaseClass.getLogger().info("Clicking login button...");
		lp=new LoginPage(BaseClass.getDriver());
		lp.clickLogin();
	}

	@Then("the user should be redirected to My Account page")
	public void the_user_should_be_redirected_to_my_account_page() 
	{
		BaseClass.getLogger().info("Redirecting to my account page");
		myacc=new MyAccountPage(BaseClass.getDriver());
		String myaccount=myacc.textMyAccountIsDisplay();
		Assert.assertEquals(myaccount, "My Account");
	}


}
