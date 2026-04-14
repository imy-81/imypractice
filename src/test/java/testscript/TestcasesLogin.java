package testscript;

import org.testng.annotations.Test;

import pageobjects.Loginpages;

public class TestcasesLogin extends Base{

	@Test
	public void verifyuser()
	
	{String unamevalue="Admin";
	String pvalue="admin123";
	
	
	
	
	Loginpages lg=new Loginpages(driver);
lg.userna(unamevalue);
	lg.pd(pvalue);
	
	lg.log();
	
	
	
	
	
	
	
	
	
	}
	
	
	
}
