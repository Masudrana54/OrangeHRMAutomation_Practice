package TestRunner;

import Config.Setup;
import Pages.LoginPage;
import Pages.PIMPage;
import com.github.javafaker.Faker;
import com.google.common.util.concurrent.FakeTimeLimiter;
import org.testng.annotations.Test;

public class PIMTestRunner extends Setup {
    @Test(priority = 1,description = "Login with valid cred")
    public void loginwithValidCred() throws InterruptedException {
        LoginPage loginPage=new LoginPage(driver);
        loginPage.login( "Admin","admin123");
        Thread.sleep(2000);

    }
    @Test(priority = 2,description = "Enter PIM Pages")
    public void enetrPimInfo() throws InterruptedException {
        PIMPage pimPage=new PIMPage(driver);
        Faker faker=new Faker();
        String firstname=faker.name().firstName();
        String middlename=faker.name().nameWithMiddle();
        String lastname=faker.name().lastName();
        String username=faker.name().username();
        String password=faker.internet().password(3,7,true);
        String confirmpassword=password;
        pimPage.inputPIMinfo(firstname,middlename,lastname,username,password,confirmpassword);
        Thread.sleep(2000);
    }
}
