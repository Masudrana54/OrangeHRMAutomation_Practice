package TestRunner;

import Config.Setup;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTestRunner extends Setup {
@Test(priority = 1,description = "Login with valid Cred")
    public void loginwithValidCred() throws InterruptedException {
        LoginPage loginPage=new LoginPage(driver);
        loginPage.login( "Admin","admin123");
        Thread.sleep(2000);

    }
}
