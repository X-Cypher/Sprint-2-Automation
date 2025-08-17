package pages;

import java.time.Duration;

import org.apache.logging.log4j.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class LoginPage {
    private static Logger logger = LogManager.getLogger(LoginPage.class);
    WebDriver driver;
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        logger.info("LoginPage initialized");
    }
    
    @FindBy(id = "username")
    WebElement userName;
    
    @FindBy(id = "password")
    WebElement password;
    
    @FindBy(id = "result")
    WebElement captchaCode;
    
    @FindBy(id = "captcha")
    WebElement captchaElement;
    
    @FindBy(id = "submit")
    WebElement submitBtn;
    
    @FindBy(id = "usernameError")
    WebElement uNameError;
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void setUserName(String user) {
        try {
            logger.info("Setting username: " + user);
            userName.clear();
            userName.sendKeys(user);
            logger.info("Username set successfully");
        } catch (Exception e) {
            logger.error("Failed to set username: " + e.getMessage());
            throw e;
        }
    }

    public void setPassword(String pwd) {
        try {
            logger.info("Setting password");
            password.clear();
            password.sendKeys(pwd);
            logger.info("Password set successfully");
        } catch (Exception e) {
            logger.error("Failed to set password: " + e.getMessage());
            throw e;
        }
    }

    public void setCaptchaElement() {
        try {
            logger.info("Setting captcha code");
            String captchaText = captchaCode.getText();
            captchaElement.clear();
            captchaElement.sendKeys(captchaText);
            logger.info("Captcha code set successfully: " + captchaText);
        } catch (Exception e) {
            logger.error("Failed to set captcha: " + e.getMessage());
            throw e;
        }
    }

    public void clickSubmitBtn() {
        try {
            logger.info("Clicking submit button");
            submitBtn.click();
            logger.info("Submit button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click submit button: " + e.getMessage());
            throw e;
        }
    }
    
    public void handleAlert() {
    	driver.switchTo().alert().accept();
    	logger.info("Login process completed");
    }
    
    public String incorrectUsernameError() {
    	try {
    		wait.until(ExpectedConditions.visibilityOf(uNameError));
    		return uNameError.getText();
    	} catch (NoSuchElementException e){
    		System.out.println("Error message could not be found");
    		return "";
    	}
    	
    	
    }

    public void login(String user, String pwd) {
        try {
            logger.info("Performing login for user: " + user);
            setUserName(user);
            setPassword(pwd);
            setCaptchaElement();
            clickSubmitBtn();
        } catch (Exception e) {
            logger.error("Login process failed: " + e.getMessage());
            throw e;
        }
    }
}
