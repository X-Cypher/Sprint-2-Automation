package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.junit.Assert;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.LoginPage;

public class LoginSteps {
	
	WebDriver driver = Hooks.driver;
	LoginPage lp = new LoginPage(driver);

	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
	    driver.get("https://webapps.tekstac.com/SeleniumApp1/SmartUniversity/login.html");
	}

	@When("user enters username {string}")
	public void user_enters_username(String user) {
	    lp.setUserName(user);
	}

	@And("user enters password {string}")
	public void user_enters_password(String pass) {
	    lp.setPassword(pass);
	}

	@And("user enters correct captcha")
	public void user_enters_correct_captcha() {
	    lp.setCaptchaElement();
	}

	@And("user clicks the submit button and accepts alert")
	public void user_clicks_the_submit_button_and_accepts_alert() {
	    lp.clickSubmitBtn();
	    lp.handleAlert();
	}

	@Then("user should be redirected to SmartUniversity home page")
	public void user_should_be_redirected_to_smart_university_home_page() {
	    String title = driver.getTitle();
	    Assert.assertEquals(title, "SmartUniversity");
	}

	@When("user clicks the login button")
	public void user_clicks_the_login_button() {
		lp.clickSubmitBtn();
	}

	@Then("user should see message {string}")
	public void user_should_see_message(String string) {
	    String error = lp.incorrectUsernameError();
	    Assert.assertEquals(error, "Username is not correct");
	}
}
