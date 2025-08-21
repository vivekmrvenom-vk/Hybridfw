package pageObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends Basepage {
	//WebDriver driver;

	public Loginpage(WebDriver driver) {
		super(driver);
	}

//	By login = By.id("input-email");
	@FindBy(id="input-email") 
	WebElement login;
	//By pws = By.id("input-password");
	@FindBy(id="input-password")
	WebElement pwd;
	//By button = By.xpath("//input[@value='Login']");
	@FindBy(xpath="//input[@value='Login']") 
	WebElement button;

	public void LoginData(String user) {
		//driver.findElement(login).sendKeys(user);
		login.sendKeys(user);
	}

	public void password(String pass) {
		//driver.findElement(pws).sendKeys(pass);
		pwd.sendKeys(pass);
	}

	public void clk() {
		//driver.findElement(button).click();
		button.click();
	}
}
