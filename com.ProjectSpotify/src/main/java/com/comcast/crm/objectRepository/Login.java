package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.webdriverUtility.WebdriverUtility;

public class Login extends WebdriverUtility {
	WebDriver driver;
	WebdriverUtility wlib = new WebdriverUtility();
	public Login(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//button[@data-testid='login-button']")
	private WebElement loginBtn;

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	public void clickLoginBtn() {
	    wlib.waitForElementToBeClickable(driver, loginBtn);
	    loginBtn.click();
	}
	
	
}
