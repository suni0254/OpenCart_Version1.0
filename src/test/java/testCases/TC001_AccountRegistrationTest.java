package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	@Test(groups= {"Regression","Master"})
	public void verify_account_registraion()
	{
		try 
		{
			logger.info("****** Starting TC001_AccountRegistrationTest ********");
			HomePage hp = new HomePage(driver);
			logger.info("Clicked on MyAccount Link");
			hp.clickMyAccount();
			logger.info("Clicked on Register Link");
			hp.clickRegister();

			AccountRegistrationPage registerpage = new AccountRegistrationPage(driver);
			registerpage.setFirstName(randomString());
			registerpage.setLastName(randomString());
			registerpage.setEmail(randomString()+"@gmail.com");
			registerpage.setTelephone(randomNumber());

			String password = randomAlphaNumeric();

			registerpage.setPassword(password);
			registerpage.setConfirmPassword(password);

			registerpage.setPrivacyPolicy();
			registerpage.clickContinue();
			logger.info("Validating Expected Message");

			String confirmMsg = registerpage.getConfirmationMsg();
			if(confirmMsg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test is Failed");
				logger.debug("Debug Logs");
				Assert.assertTrue(false);
			}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("****** Finished TC001_AccountRegistrationTest ********");
	}


}
