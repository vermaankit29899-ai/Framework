package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.Loans;
import pageObjects.Login;
import testBase.BaseClass;

public class TC002_LoanTest extends BaseClass {

    @Test
    public void verify()
    {
        logger.info("********* Starting Test Case **********");

        try {

            Login log = new Login(driver);
            log.sendPass();
            log.sendPass();
            log.loginBtn();

            Loans loan = new Loans(driver);
            loan.loanBtn();

        }
        catch (Exception e)
        {
            Assert.fail();
        }

        logger.info("*********** Finish ****************");

    }

}
