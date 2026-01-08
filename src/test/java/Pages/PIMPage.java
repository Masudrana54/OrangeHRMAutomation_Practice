package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import javax.naming.Name;
import java.util.List;

public class PIMPage {

@FindBy(className = "oxd-main-menu-item-wrapper")
List<WebElement> pimmenu;
@FindBy(className = "oxd-button")
List<WebElement> addButton;
@FindBy(name = "firstName")
WebElement inputFirstname;
    @FindBy(name = "middleName")
    WebElement inputmiddletname;
    @FindBy(name = "lastName")
    WebElement inputlasttname;
    @FindBy(className = "oxd-switch-input")
    List<WebElement> clickswitchbutton;
    @FindBy(className = "oxd-input")
    List<WebElement> inputUserinfo;
    @FindBy(className = "oxd-input")
    List<WebElement> inputpassword;
    @FindBy(className = "oxd-input")
    List<WebElement> inputconfirmpassword;
    @FindBy(xpath = "//button[@type='submit']")
    WebElement SubmitButton;



    public PIMPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    public void inputPIMinfo( String firstname,String middlename, String lastname,String username,String password,String confirmpassword) throws InterruptedException {
        pimmenu.get(1).click();
        Thread.sleep(2000);
        addButton.get(2).click();
        Thread.sleep(2000);
        inputFirstname.sendKeys(firstname);
        Thread.sleep(2000);
        inputmiddletname.sendKeys(middlename);
        Thread.sleep(2000);
        inputlasttname.sendKeys(lastname);
        Thread.sleep(2000);
        clickswitchbutton.get(0).click();
        Thread.sleep(2000);
        inputUserinfo.get(5).sendKeys(username);
        Thread.sleep(2000);
        inputpassword.get(6).sendKeys(password);
        Thread.sleep(2000);
        inputconfirmpassword.get(7).sendKeys(confirmpassword);
        Thread.sleep(2000);
        SubmitButton.click();
        Thread.sleep(2000);





    }
}
