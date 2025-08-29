package base;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.cucumber.java.Before;

public class BaseClass 
{
	
	public static WebDriver driver;
	public static Properties p;
	public static Logger log;
	
	public static WebDriver initializeBrowser() throws IOException
	{
		p=getProperties();
		String execution_env=p.getProperty("execution_env");
		String browser=p.getProperty("browser");
		String os=p.getProperty("os");
		
		if(execution_env.equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities=new DesiredCapabilities();
			
			//choose OS
			switch(os.toLowerCase())
			{
				case "windows": 
					capabilities.setPlatform(Platform.WIN11); 
					break;
				case "Linux": 
					capabilities.setPlatform(Platform.LINUX); 
					break;
				case "mac": 
					capabilities.setPlatform(Platform.MAC); 
					break;
				default: 
					System.out.println("Invalid Operating System"); 
					return null;
			}			
			
			//choose browser
			switch(browser.toLowerCase())
			{
				case "chrome": 
					capabilities.setBrowserName("chrome"); 
					break;
				case "edge": 
					capabilities.setBrowserName("MicrosoftEdge"); 
					break;
				case "firefox": 
					capabilities.setBrowserName("firefox"); 
					break;
				default: 
					System.out.println("Invalid Browser Name"); 
					return null;			
			}
			
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities); 
			//We have to use RemoteWebDriver for Grid execution
		}
		else if (execution_env.equalsIgnoreCase("local"))
		{
			switch(browser.toLowerCase())
			{
				case "chrome": 
					driver = new ChromeDriver(); 
					break;
				case "edge": 
					driver = new EdgeDriver(); 
					break;
				case "firefox":
					driver = new FirefoxDriver();
					break;
				default: 
					System.out.println("Invalid Browser Name"); 
					driver=null; 
			}		
			driver.manage().deleteAllCookies();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
		}
		return driver;
	}
	
	public static WebDriver getDriver()
	{
		return driver;
	}
	
	public static Properties getProperties() throws IOException
	{
		FileReader file=new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		p=new Properties();
		p.load(file);
		return p;
	}
	
	public static Logger getLogger()
	{
		log = LogManager.getLogger();
		return log;
	}
	
	public static String randomString()
	{
		String randomString=RandomStringUtils.randomAlphabetic(10);
		return randomString;
	}
	
	public static String randomNumber()
	{
		String randomNumber=RandomStringUtils.randomNumeric(10);
		return randomNumber;
	}
	
	public static String randomStringNumber()
	{
		String randomString=RandomStringUtils.randomAlphabetic(5);
		String randomNumber=RandomStringUtils.randomNumeric(5);
		return (randomString+"#"+randomNumber);
	}
	

}
