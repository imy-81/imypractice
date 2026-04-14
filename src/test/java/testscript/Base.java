package testscript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {

	
	public WebDriver driver;
	
	
	@BeforeMethod
	public void browserinitialization()
	
	{
	 driver = new ChromeDriver();
	 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		
	}
	
	
	
	
	@AfterMethod
	
	public void browserCloseAndQuit()
	
	{
		
		//driver.close();
		//driver.quit();
	}
}

	
	
	
	
	
	
	
	
	
	
	

