package stepDefinitions;

import java.io.*;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.StudentRegistrationPage;
import utils.ExcelUtils;

public class StudentRegistrationSteps {
	WebDriver driver = Hooks.driver;
	StudentRegistrationPage sp = new StudentRegistrationPage(driver);
	String[] data;
	
	
	@Given("user is on the student registration page")
	public void user_is_on_the_student_registration_page() {
	    driver.get("https://webapps.tekstac.com/SeleniumApp1/SmartUniversity/add_stud.html");
	}

	@When("user fills registration form from row {int}")
	public void user_fills_registration_form_from_row(Integer row) throws FileNotFoundException, IOException {
	    data = ExcelUtils.getExcelData(row);
	    sp.setStudentName(data[0]);
	    sp.setFatherName(data[1]);
	    if(data[2] != null) {
	    	sp.setContactNumber(data[2]);
	    }
	    sp.setEmailId(data[3]);
	    sp.setDepartment(data[4]);
	    sp.setDateOfBirth(data[5], data[6], data[7]);
	    sp.setGender(data[8]);
	    sp.setCountry(data[9]);
	    sp.setCity(data[10]);
	    sp.setState(data[11]);
	    sp.setHscMark(data[12]);
	    sp.setSslcMark(data[13]);
	    
	    boolean picUploaded = data[14].equals("Yes")? true:false;
	    if(picUploaded) {
	    	sp.clickPhotoBtn();
	    }
	}

	@And("user clicks the Add Student button")
	public void user_clicks_the_add_student_button() {
		sp.clickAddStudentBtn();
	}

	@Then("student should be registered successfully")
	public void student_should_be_registered_successfully() throws InterruptedException {
		Thread.sleep(2000);
		boolean reg =  sp.validateTableEntry();
		Assert.assertTrue(reg);
	}

	@Then("student should not be registered and {string} error is shown")
	public void student_should_not_be_registered_and_error_is_shown(String errorMsg) {
		String actualError = null;
		if(errorMsg.contains("photo")) {
			actualError = sp.getPhotoError();
		} else {
			actualError = sp.getNumberError();
		}
		Assert.assertEquals(actualError, errorMsg);
	}
}
