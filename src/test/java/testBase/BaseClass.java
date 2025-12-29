package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;  //Log4j
	public Properties prop;
	
	@SuppressWarnings("deprecation")
	@BeforeClass(groups={"Sanity", "Regression", "Master"})
	@Parameters({"os", "browser"})
	public void setup(String os, String browser) throws InterruptedException, IOException
	{
		//loading config.properties file
		FileReader file = new FileReader("./src/test/resources/config.properties");
		
		//reading properties file
		prop = new Properties();
		prop.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		if(prop.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		
			switch(browser.toLowerCase())
			{
				case "chrome" : driver = new ChromeDriver();
				logger.info("**** Chrome Driver Launched ****");
				break;
				
				case "edge" : driver = new EdgeDriver();
				logger.info("**** Edge Driver Launched ****");
				break;
				
				default : System.out.println("Invalid browser name");
				logger.info("**** Inavlid browser name ****");
				return;		
			}
		}
		
		//else condition satisfies 'execution_env = remote' from config.properties file
		else if(prop.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//os
			if (os.equalsIgnoreCase("windows")) 
			{
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching OS found!");
				return;
			}
			
			//browser
			switch(browser.toLowerCase())
			{
				case "chrome": capabilities.setBrowserName("chrome"); 
				break; 
				
				case "edge": capabilities.setBrowserName("MicrosoftEdge"); 
				break;
				
				default: System.out.println("No matching browser found!"); 
				return;
			}
			
			driver = new RemoteWebDriver(new URL(" http://192.168.68.107:4444/wd/hub"), capabilities);
			
		}
		
//		driver.manage().deleteAllCookies(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
//		driver.get("http://localhost/opencart/upload/"); 
		driver.get(prop.getProperty("url"));	
		logger.info("**** URL fetched from properties file ****");
		driver.manage().window().maximize();
	}

	@AfterClass(groups={"Sanity", "Regression", "Master"})
	public void tearDown()
	{
		driver.quit();
	}
	
	//for generating random string
	public String randomeString() {
		@SuppressWarnings("deprecation")
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	//for generating random number
	public String randomeNumeric() {
		@SuppressWarnings("deprecation")
		String generatedNumeric = RandomStringUtils.randomNumeric(7);
		return generatedNumeric;
	}
	
	//for generating random alphanumeric
	public String randomeAlphaNumeric() {
		@SuppressWarnings("deprecation")
		String generatedAlphaNumeric = RandomStringUtils.randomAlphanumeric(8);
		return generatedAlphaNumeric;
	}
	
	public String captureScreen(String tname) throws IOException {
	    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	    TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
	    File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

	    String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
	    File targetFile = new File(targetFilePath);

	    sourceFile.renameTo(targetFile);
	    return targetFilePath;
	}
	
}
