package pages;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class StudentRegistrationPage {
    private static Logger logger = LogManager.getLogger(StudentRegistrationPage.class);
    WebDriver driver;
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    
    public StudentRegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        logger.info("StudentRegistrationPage initialized");
    }
    
    @FindBy(id = "studName")
    WebElement studentName;
    
    @FindBy(id = "fatherName")
    WebElement fatherName;
    
    @FindBy(id = "phoneNo")
    WebElement contactNumber;
    
    @FindBy(id = "emaiId")
    WebElement emailId;
    
    @FindBy(id = "department")
    WebElement department;
    
    @FindBy(id = "dob-day")
    WebElement day;
    
    @FindBy(id = "dob-month")
    WebElement month;
    
    @FindBy(id = "dob-year")
    WebElement year;
    
    @FindBy(id = "male")
    WebElement genderMale;
    
    @FindBy(id = "female")
    WebElement genderFemale;

    @FindBy(id = "country")
    WebElement country;
    
    @FindBy(id = "city")
    WebElement city;
    
    @FindBy(id = "state")
    WebElement state;

    @FindBy(id = "sslcMark")
    WebElement sslcMark;

    @FindBy(id = "plusTwoMark")
    WebElement hscMark;

    @FindBy(id = "file1")
    WebElement photoBtn;
    
    @FindBy(id = "addStudent-now")
    WebElement addStudentBtn;
    
    @FindBy(id = "resetStudent-now")
    WebElement resetBtn;
    
    @FindBy(id = "completed")
    WebElement photoUploadMsg;
    
    @FindBy(id = "uploadErr")
    WebElement photoError;
    
    @FindBy(id = "phoneErr")
    WebElement numberError;

    public void setStudentName(String name) {
        try {
            logger.info("Setting student name: " + name);
            studentName.clear();
            studentName.sendKeys(name);
            logger.info("Student name set successfully");
        } catch (Exception e) {
            logger.error("Failed to set student name: " + e.getMessage());
            throw e;
        }
    }

    public void setFatherName(String fName) {
        try {
            logger.info("Setting father name: " + fName);
            fatherName.clear();
            fatherName.sendKeys(fName);
            logger.info("Father name set successfully");
        } catch (Exception e) {
            logger.error("Failed to set father name: " + e.getMessage());
            throw e;
        }
    }

    public void setContactNumber(String num) {
        try {
            logger.info("Setting contact number: " + num);
            contactNumber.clear();
            contactNumber.sendKeys(num);
            logger.info("Contact number set successfully");
        } catch (Exception e) {
            logger.error("Failed to set contact number: " + e.getMessage());
            throw e;
        }
    }

    public void setEmailId(String email) {
        try {
            logger.info("Setting email ID: " + email);
            emailId.clear();
            emailId.sendKeys(email);
            logger.info("Email ID set successfully");
        } catch (Exception e) {
            logger.error("Failed to set email ID: " + e.getMessage());
            throw e;
        }
    }

    public void setDepartment(String dept) {
        try {
            logger.info("Selecting department: " + dept);
            Select s = new Select(department);
            s.selectByVisibleText(dept);
            logger.info("Department selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select department: " + e.getMessage());
            throw e;
        }
    }

    public void setDay(String d) {
        try {
            logger.info("Selecting day: " + d);
            Select s = new Select(day);
            s.selectByVisibleText(d);
            logger.info("Day selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select day: " + e.getMessage());
            throw e;
        }
    }

    public void setMonth(String m) {
        try {
            logger.info("Selecting month: " + m);
            Select s = new Select(month);
            s.selectByVisibleText(m);
            logger.info("Month selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select month: " + e.getMessage());
            throw e;
        }
    }

    public void setYear(String y) {
        try {
            logger.info("Selecting year: " + y);
            Select s = new Select(year);
            s.selectByVisibleText(y);
            logger.info("Year selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select year: " + e.getMessage());
            throw e;
        }
    }

    public void setGender(String gender) {
        try {
            logger.info("Selecting gender: " + gender);
            if("male".equalsIgnoreCase(gender)) {
                genderMale.click();
            } else {
                genderFemale.click();
            }
            logger.info("Gender selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select gender: " + e.getMessage());
            throw e;
        }
    }

    public void setCountry(String c) {
        try {
            logger.info("Selecting country: " + c);
            Select s = new Select(country);
            s.selectByVisibleText(c);
            logger.info("Country selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select country: " + e.getMessage());
            throw e;
        }
    }

    public void setCity(String c) {
        try {
            logger.info("Selecting city: " + c);
            Select s = new Select(city);
            s.selectByVisibleText(c);
            logger.info("City selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select city: " + e.getMessage());
            throw e;
        }
    }

    public void setState(String st) {
        try {
            logger.info("Selecting state: " + st);
            Select s = new Select(state);
            s.selectByVisibleText(st);
            logger.info("State selected successfully");
        } catch (Exception e) {
            logger.error("Failed to select state: " + e.getMessage());
            throw e;
        }
    }

    public void setSslcMark(String sslc) {
        try {
            logger.info("Setting SSLC marks: " + sslc);
            sslcMark.clear();
            sslcMark.sendKeys(sslc);
            logger.info("SSLC marks set successfully");
        } catch (Exception e) {
            logger.error("Failed to set SSLC marks: " + e.getMessage());
            throw e;
        }
    }

    public void setHscMark(String hsc) {
        try {
            logger.info("Setting HSC marks: " + hsc);
            hscMark.clear();
            hscMark.sendKeys(hsc);
            logger.info("HSC marks set successfully");
        } catch (Exception e) {
            logger.error("Failed to set HSC marks: " + e.getMessage());
            throw e;
        }
    }

    public void clickPhotoBtn() {
        try {
            logger.info("Clicking photo button");
            photoBtn.click();
            logger.info("Photo button clicked successfully");
            wait.until(ExpectedConditions.visibilityOf(photoUploadMsg));
        } catch (Exception e) {
            logger.error("Failed to upload photo: " + e.getMessage());
            throw e;
        }
    }

    public void clickAddStudentBtn() {
        try {
            logger.info("Clicking Add Student button");
            addStudentBtn.click();
            logger.info("Add Student button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click Add Student button: " + e.getMessage());
            throw e;
        }
    }

    public void clickResetBtn() {
        try {
            logger.info("Clicking Reset button");
            resetBtn.click();
            logger.info("Reset button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click Reset button: " + e.getMessage());
            throw e;
        }
    }

    public void setDateOfBirth(String day, String month, String year) {
        try {
            logger.info("Setting date of birth: " + day + "/" + month + "/" + year);
            setDay(day);
            setMonth(month);
            setYear(year);
            logger.info("Date of birth set successfully");
        } catch (Exception e) {
            logger.error("Failed to set date of birth: " + e.getMessage());
            throw e;
        }
    }
    public boolean validateTableEntry() {
    	List<WebElement> elmts = driver.findElements(By.xpath("//tr"));
    	if(elmts.size() == 3) {
    		return true;
    	} else {
    		return false;
    	}
    }
    
    public String getPhotoError() {
    	wait.until(ExpectedConditions.visibilityOf(photoError));
    	return photoError.getText();
    }
    
    public String getNumberError() {
    	wait.until(ExpectedConditions.visibilityOf(numberError));
    	return numberError.getText();
    }
}
