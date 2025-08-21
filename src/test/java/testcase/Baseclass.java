package testcase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;

public class Baseclass {
	static public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(alwaysRun=true)
	@Parameters({"os","browser"})
	public void setup(String o, String br) throws IOException
	{
			FileReader file= new FileReader("C:\\Users\\vivek\\Documents\\workspace-spring-tools-for-eclipse-4.31.0.RELEASE\\Hybridfw\\src\\test\\java\\config.properties");
		
		p=new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());//Log4j
		
		switch(br.toLowerCase())
		{
		case "chrome":
			driver = new ChromeDriver();
		//	logger.info("Chrome browser launched successfully");
			break;
		case "firefox":
			 WebDriverManager.firefoxdriver().setup();
			driver= new FirefoxDriver();
			break;
		default: System.out.println("no browser is matching");return;
		}
		
	//	driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/home");
//	driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.get(p.getProperty("appurl2"));
		driver.manage().window().maximize();
	}

	@AfterClass(alwaysRun=true)
	public void tearDown()
	{
		driver.close();
	}
	
	// randomalphaNumeric() without using external dependency-commons-lang3
//	public String randomString() {
//     StringBuilder sb = new StringBuilder();
//     String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
//     int length = 10; // Length of the random string
//     for (int i = 0; i < length; i++) {
//         int index = (int) (Math.random() * characters.length());
//         sb.append(characters.charAt(index));
//     }
//     return sb.toString();
// }
	public String randomeString()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomeNumber()
	{
		String generatedString=RandomStringUtils.randomNumeric(10);
		return generatedString;
	}
	
	public String randomAlphaNumeric()
	{
		String str=RandomStringUtils.randomAlphabetic(3);
		String num=RandomStringUtils.randomNumeric(3);
		
		return (str+"@"+num);
	}
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
}
