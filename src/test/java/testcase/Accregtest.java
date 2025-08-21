package testcase;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Accregpage;
import pageObject.Homepage;


public class Accregtest extends Baseclass {
	
	
	// This class is used to test the account registration functionality
	// It uses Page Object Model (POM) design pattern for better maintainability and
	// readability

	// WebDriver instance
	
//	@BeforeClass
//	public void setup()
//	{
//		driver=new ChromeDriver();
//		WebDriverManager.chromedriver().setup();
//		driver.manage().deleteAllCookies();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=common/home");
//		driver.manage().window().maximize();
//	}
//	
//	@AfterClass
//	public void tearDown()
//	{
//		driver.close();
//	}
	
	
	@Test(groups={"Regression"})
	public void verify_account_registration()
	{
		logger.info("Starting Account Registration Test");
		logger.debug("Initializing WebDriver and navigating to homepage");
		try {
		Homepage hp=new Homepage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account");
		hp.clickRegister();
		logger.info("Clicked on Register link");
		
		Accregpage regpage=new Accregpage(driver);
		
		logger.info("Filling registration form");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");// randomly generated the email
		regpage.setTelephone(randomeNumber());
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Clicked on Continue button");

		String confmsg=regpage.getConfirmationMsg();
		
		if(confmsg.contains("Your Account Has Been Created!"))
        {
            Assert.assertTrue(true);
        }
        else
        {
           logger.error("Account registration failed");
           
           logger.debug("test fail");
           Assert.assertTrue(false);
        }
		
		logger.info("Account registration successful");
        }
		catch(Exception e) {
           Assert.fail();
        }
		finally {
            logger.info("Account registration test completed");
        }
	//	Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		


	}
	}
