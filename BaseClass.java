package module1package.Amazon2Project;





import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import Utilities.ListnerLogic;

public class BaseClass 
{
public static WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void launch(@Optional("chrome") String browser)
	  {
		if(browser.equalsIgnoreCase("CHROME"))
		{
			driver=new ChromeDriver();
		}
		  else if(browser.equalsIgnoreCase("FIREFOX"))
		{
			   driver=new FirefoxDriver();
		}
		 
		   ChromeOptions options=new ChromeOptions();
			//options.addArguments("--headless");
			
		   
		  //  options.addArguments("start-maximized");
		    ChromeOptions options3=new ChromeOptions();
			options3.addArguments("--incognito");
			
		   driver=new ChromeDriver(options3);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
			driver.get("https://www.amazon.in");
			//ListnerLogic.driver=driver;
		
		
		
	  }	
		
		
	@AfterMethod
	public void quit() throws InterruptedException 
	{
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}

