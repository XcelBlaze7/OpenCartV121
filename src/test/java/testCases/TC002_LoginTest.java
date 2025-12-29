package testCases;

import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

    @Test(groups={"Sanity", "Master"})
    public void verify_login() {
        logger.info("****** Starting TC_002_LoginTest *****");

        // HomePage
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        // LoginPage
        LoginPage lp = new LoginPage(driver);
        lp.setEmail(prop.getProperty("email"));
        lp.setPassword(prop.getProperty("password"));
        lp.clickLogin();

        // MyAccountPage
        MyAccountPage macc = new MyAccountPage(driver);
        boolean targetPage = macc.isMyAccountPageExists();

        if (targetPage) {
            logger.info("Login successful - My Account page displayed.");
            assert true;
        } else {
            logger.error("Login failed - My Account page not displayed.");
            assert false;
        }

        logger.info("****** Finished TC_002_LoginTest *****");
    }
}