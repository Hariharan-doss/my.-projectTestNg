package org.pojo;


import org.baseClass.baseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class AdactinLoginPage extends baseClass  {
	
	public AdactinLoginPage() {
		PageFactory.initElements(driver, this);
		
	}
	@CacheLookup
	
	@FindAll({
		
		@FindBy(xpath = "//input[@type='text']"),
		@FindBy(name = "username")
		
	})
	
	private WebElement txtuser;
	
	@CacheLookup
	@FindBy(id = "password")
	private WebElement txtpass;
	@CacheLookup
	@FindBy(id = "login")
	private WebElement clklogin;

	public WebElement getTxtuser() {
		return txtuser;
	}

	public WebElement getTxtpass() {
		return txtpass;
	}

	public WebElement getClklogin() {
		return clklogin;
	}
	
	


	
	
}
