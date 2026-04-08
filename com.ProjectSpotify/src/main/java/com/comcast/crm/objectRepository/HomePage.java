package com.comcast.crm.objectRepository;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//input[@data-testid=\"search-input\"]")
	private WebElement searchFld;

	@FindBy(xpath = "//button[@data-testid='user-widget-link']")
	private WebElement accIcon;

	@FindBy(xpath = "//button[@data-testid='user-widget-dropdown-logout']")
	private WebElement logoutBtn;
	

	
	

	@FindBy(xpath="//section[@data-testid='artists-search-entity-shelf' and contains(.,'Artist') and contains(.,'\"+singer+\"')]//a[contains(.,'\"+singer+\"')]")
	WebElement selectsingers;
	
	public WebElement getSelectsingers() {
		return selectsingers;
	}
	public WebElement getAccIcon() {
		return accIcon;
	}

	public WebElement getLogOutBtn() {
		return logoutBtn;
	}

	public WebElement getSearchFld() {
		return searchFld;
	}

	public void clicksearchFld() {

		// searchFld.click();
	}

	public void searchSingerAndPressEnter(String singerName) throws InterruptedException {
		searchFld.click();
		searchFld.clear();
		searchFld.sendKeys(singerName);
		searchFld.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		//selectsingers.click();
		
	}

	public void logoutButton() {
		Actions act = new Actions(driver);
		act.moveToElement(accIcon).click().perform();
		logoutBtn.click();
	}

}
