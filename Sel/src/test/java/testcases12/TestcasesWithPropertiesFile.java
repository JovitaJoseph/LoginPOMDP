package testcases12;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.SetBrowser1;
import pages.HomePage;
import utilityFiles.TestDataProvider;

public class TestcasesWithPropertiesFile extends SetBrowser1 {

    HomePage homePage;

    @Test(dataProvider = "credentialsProvider", dataProviderClass = TestDataProvider.class)
    public void loginTest(String username, String password) {
        homePage = new HomePage(driver);
        homePage.setUsername(username);
        homePage.setPassword(password);
        homePage.clickLogin();

        if (username.equals("student") && password.equals("Password123")) {
            Assert.assertTrue(driver.getPageSource().contains("Logged In Successfully"),
                    "Login should succeed for valid credentials");
            
        } else {
            String error = homePage.getErrorMessage();
            Assert.assertTrue(error.contains("Your username is invalid!") ||
                              error.contains("Your password is invalid!"),
                    "Login should fail for invalid credentials: " + username + "/" + password);
        }
    }
}