package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverSetup {
	public static WebDriver driver;
	public static WebDriver getDriver() {
		if(driver == null) {
			driver = new ChromeDriver();
		}
		return driver;
	}
	public static void setDriver(WebDriver driver1) {
		driver = driver1;
	}
}
