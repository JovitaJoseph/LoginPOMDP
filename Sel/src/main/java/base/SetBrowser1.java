package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SetBrowser1 {


public WebDriver driver;

@BeforeMethod
public void getDriverInstance() {
driver = new ChromeDriver();
WebDriverManager.chromedriver().setup();
driver.manage().window().maximize();
driver.manage().deleteAllCookies();
driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://practicetestautomation.com/practice/");
}


@AfterMethod
public void closeBrowser() {
	if (driver !=null) {
		driver.quit();
	}
}

}
