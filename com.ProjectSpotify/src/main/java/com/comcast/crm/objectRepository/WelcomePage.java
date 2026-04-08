package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	WebDriver driver;

	public WelcomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath =("//input[@id='username']"))
	private WebElement usernameEdt;

	@FindBy(xpath = "//span[contains(text(),'Continue')]")
	private WebElement continueEdt;

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getContinueEdt() {
		return continueEdt;
	}

	public void emailEnter(String email) {

		usernameEdt.sendKeys(email);

	}

	public void ClickContinueBtn() {
		continueEdt.click();
	}

}
