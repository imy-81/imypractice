package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpages  {

	
	//locator
	
	@FindBy(xpath="//input[@placeholder='Username']")WebElement user;
	
	@FindBy(xpath="//input[@placeholder='Password']")WebElement pswd;
	
	
	@FindBy(xpath="//button[normalize-space()='Login']")WebElement login;

	//constructor
	public WebDriver driver;
	



	public  Loginpages(WebDriver driver)
	{
		this.driver=driver;
	PageFactory.initElements(driver, this);
		
		
		
	}
	
	

//actions
public void userna(String unamevalue)
{
	user.sendKeys(unamevalue);
}
public void pd(String pvalue)
{pswd.sendKeys(pvalue);
}
public void log()
{
	
login.click();}








}