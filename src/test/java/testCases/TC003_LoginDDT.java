package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups="DataDriven") // getting data provider from different class
	public void verify_loginDDT(String email, String password, String exp) 
	{
		logger.info("**** Starting TC003_LoginDDT ****");
		
	    try {
			// HomePage
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();

			// LoginPage
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(password);
			lp.clickLogin();

			// MyAccountPage
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageExists();

			/* Data is valid - login successful - test passed - logout
			 * 					login unsuccessful - test failed
			 * 
			 * Data is invalid - login successful - test failed - logout
			 * 					login unsuccessful - test passed
			 */
			
			if(exp.equalsIgnoreCase("valid")) {
					if(targetPage) 
					{
						Assert.assertTrue(true);
						macc.clickLogout();
					}
					else 
					{
						Assert.assertTrue(false);
					}
			}
			else if(exp.equalsIgnoreCase("invalid")) 
			{
					if(targetPage) 
					{
						macc.clickLogout();
						Assert.assertTrue(false);    				
					}	
					else 
					{
						Assert.assertTrue(true);
					}
			}
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail();;
		}
	    
	    logger.info("**** Execution completed for TC003_LoginDDT ****");
	}
	
}
