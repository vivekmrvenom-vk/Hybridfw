package testcase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Homepage;
import pageObject.Loginpage;
import pageObject.Myaccpage;
import utilities.Dataprovider;

public class LoginDDT extends Baseclass {
	
	@Test(dataProvider="Logindata",dataProviderClass=Dataprovider.class)
	public void verify_loginDDT(String email, String password, String exp)
	{
		
		
		
	
		//Home page
			Homepage hp=new Homepage(driver);
			hp.clickMyAccount();
			hp.clickLogin(); //Login link under MyAccount
				
			//Login page
			Loginpage lp=new Loginpage(driver);
			lp.LoginData(email);
			lp.password(password);
			lp.clk(); //Login button
				
			//My Account Page
			Myaccpage macc=new Myaccpage(driver);
			boolean targetPage=macc.isMyAccountPageExists();
			
			if(exp.equalsIgnoreCase("Valid"))
			{
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
			
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(false);
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
		
	}
}
