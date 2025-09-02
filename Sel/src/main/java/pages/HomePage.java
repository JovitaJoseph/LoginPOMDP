package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

private WebDriver driver;
	
	private By uname=By.id("username");
	private	By pword=By.id("password");
	private	By login= By.id("submit");
	private By successMessage = By.tagName("h1");
	private By errorMessage = By.id("error");

	public HomePage (WebDriver driver) {
	this.driver = driver;
	}
	
	
	public void enterUN(String UN) {
		driver.findElement(uname).sendKeys(UN);
		
	}

	public void enterPWD(String pwd) {
		driver.findElement(uname).sendKeys(pwd);
		
	}

	public void clickSubmit(String UN) {
		driver.findElement(login).click();
		
	}
	
	
}
