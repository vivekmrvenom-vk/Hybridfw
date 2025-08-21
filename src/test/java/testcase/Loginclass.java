package testcase;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.Homepage;
import pageObject.Loginpage;
import pageObject.Myaccpage;

public class Loginclass extends Baseclass {
	  
	  
		@Test(groups={"Sanity"})
		void test1() {
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    Homepage hp=new Homepage(driver);
		    hp.clickMyAccount();
		    
		    hp.clickLogin();
		    
		    Loginpage lp=new Loginpage(driver);
		    lp.LoginData(p.getProperty("email"));
		    lp.password(p.getProperty("password"));
		    lp.clk();
		 
		    Myaccpage mp=new Myaccpage(driver);
		    //mp.isMyAccountPageExists();
		    Assert.assertEquals(true, mp.isMyAccountPageExists());
		}
		
		
		
		


}
