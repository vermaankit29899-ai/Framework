package testCases;

import org.testng.annotations.Test;
import pageObjects.Login;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass {

    @Test
    public void test() {


        logger.info("***** Starting TC001 *****");

        Login log = new Login(driver);
        log.sendUser();

        logger.info("***** Send Username *****");

        log.sendPass();

        logger.info("***** Send Password *****");

        log.loginBtn();
    }

}
