package hooks;


import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.cucumber.java.*;
import utils.*;

public class Hooks {

	private static Logger logger = LogManager.getLogger(Hooks.class);
    public static WebDriver driver;

    @Before
    public void setUp() {
        try {
            logger.info("Setting up browser and initializing driver");
            String browser = ConfigReader.getProperty("browser");
            
            switch (browser.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                    
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                    
                case "edge":
                	System.setProperty("webdriver.edge.driver", "D:/edgedriver_win64/msedgedriver.exe/");
                    driver = new EdgeDriver();
                    break;
                    
                case "safari":
                	driver = new SafariDriver();
                    break;
                    
                default:
                    logger.error("Browser not supported: " + browser);
                    throw new RuntimeException("Browser not supported: " + browser);
            }
            
            int implicitWait = Integer.parseInt(ConfigReader.getProperty("implicitWait"));
            
            driver.manage().window().maximize();
            
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));            
            logger.info("Browser setup completed successfully");
            
        } catch (Exception e) {
            logger.error("Failed to setup browser: " + e.getMessage());
            throw e;
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Scenario failed: " + scenario.getName());
                
            } else {
                logger.info("Scenario passed: " + scenario.getName());
            }
            captureScreenshot(scenario);
            driver.quit();            
        } catch (Exception e) {
            logger.error("Error during teardown: " + e.getMessage());
        }
    }

    public void captureScreenshot(Scenario scenario) {
        try {
            if (driver != null) {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                String path = ConfigReader.getProperty("screenshotPath");
                FileUtils.copyFile(screenshot, new File(path + "//" + scenario.getName() +".png"));
                logger.info("Screenshot captured: " + scenario.getName());
            }
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: " + e.getMessage());
        }
    }

//    public static WebDriver getDriver() {
//        return driver;
//    }
}
