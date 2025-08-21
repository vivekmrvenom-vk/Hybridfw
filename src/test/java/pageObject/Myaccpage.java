package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class Myaccpage extends Basepage {

	public Myaccpage(WebDriver driver) {
		super(driver);
	}

	public void Acctitile() {
		// title of the page 
					String title = driver.getTitle();
					System.out.println(title);
					if (title.equals("My Account")) {
						System.out.println("Login successful");
					} else {
						System.out.println("Login failed");
					}
	}
	// Acc confirmation and Logout 
	
	@FindBy(xpath = "//h2[text()='My Account']") // MyAccount Page heading
	WebElement msgHeading;
	
	@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
	WebElement lnkLogout;
	

	public boolean isMyAccountPageExists()   // MyAccount Page heading display status
	{
		try {
			return (msgHeading.isDisplayed());
		} catch (Exception e) {
			return (false);
		}
	}

	public void clickLogout() {
		lnkLogout.click();

	}
	

}
