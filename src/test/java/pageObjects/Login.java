package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login extends BasePage{


    public Login(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath="//*[@id=\"body_txtUserID\"]")
    WebElement username;

    @FindBy(xpath="//*[@id=\"body_txtPassword\"]")
    WebElement password;

    @FindBy(xpath="//*[@id=\"body_btnLogin\"]")
    WebElement login;

    public void sendUser()
    {
        username.sendKeys("donhere");
    }

    public void sendPass()
    {
        password.sendKeys("don@123");
    }
    public void loginBtn()
    {
        login.click();
    }



}
