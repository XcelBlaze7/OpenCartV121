package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups={"Regression", "Master"})
	public void verify_account_registration()
	{
		logger.info("**** Starting TC001_AccountRegistrationTest ****");
		
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			logger.info("**** Clicked on My Account link ****");
			
			hp.clickRegister();
			logger.info("**** Clicked on Register link ****");
			
			AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
//		regpage.setFirstName(randomString().toUpperCase());
//		regpage.setLastName(randomString().toUpperCase());
//		regpage.setEmail(randomString() + "@gmail.com"); // randomly generated
//		regpage.setTelephone(randomNumber());
//
//		String password = randomAlphaNumeric();
			logger.info("**** Provoding customer details ****");
			regpage.setFirstName(randomeString().toUpperCase());
			regpage.setLastName(randomeString().toUpperCase());
			regpage.setEmail(randomeString()+"@gmail.com"); // randomly generated
			regpage.setTelephone(randomeNumeric());

			String password = randomeAlphaNumeric();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);

			regpage.setPrivacyPolicy();
			regpage.clickContinue();
			
			logger.info("**** Validating expected message ****");
			String confmsg = regpage.getConfirmationMsg();
			if(confmsg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("**** Test failed ****");
				logger.debug("**** Debug logs ****");
				Assert.assertTrue(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail();
		}
		
		logger.info("**** Execution of TC001 is Completed ****");

	}	
	
}
