package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import testBase.BaseClass;

public class Loans extends BasePage {


    public Loans(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//*[@id=\"GeneralTabMenu_Loans_li_Cust\"]/span")
    WebElement loan;

    public void loanBtn()
    {
        loan.click();
    }


}
