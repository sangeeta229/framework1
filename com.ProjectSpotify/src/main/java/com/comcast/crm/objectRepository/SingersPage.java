package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.generic.webdriverUtility.WebdriverUtility;

public class SingersPage extends WebdriverUtility{
	WebDriver driver;

	public SingersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath="//span[text()='Artists']")
	private WebElement singerAcc;

	public WebElement getSingerAcc() {
		return singerAcc;
	}
	@FindBy(xpath="//div[@id='card-subtitle-spotify:artist:4IKVDbCSBTxBeAsMKjAuTs-0']/parent::div[@class='e-10180-card__column e-10180-card__interactive']/child::a[@class='UTAdrJMU_kwRYbxi']")
	private WebElement parsinger;

	public WebElement getParsinger() {
		return parsinger;
	}
	
	//div[@id='card-subtitle-spotify:artist:4IKVDbCSBTxBeAsMKjAuTs-0']/parent::div[@class='e-10180-card__column e-10180-card__interactive']/child::a[@class='UTAdrJMU_kwRYbxi']
//	@FindBy(xpath="(//section[@data-testid='artists-search-entity-shelf' and contains(.,'Artist') and contains(.,'\"+singer+\"')]//a[contains(.,'\"+singer+\"')]")
//	private WebElement singerAcc;
//
//	public WebElement getSingerAcc() {
//		return singerAcc;
//	}
//	
//	public void  clickSingerAcc() {
//		singerAcc.click();
//	}
	
	
	
	
	/*
	 * @FindBy(
	 * xpath="//div[@id='card-subtitle-spotify:artist:1plObTufEAfeL1hk8Qz24v-0']/parent::div[@class='e-10180-card__column e-10180-card__interactive']/child::a[@class='UTAdrJMU_kwRYbxi']"
	 * ) private WebElement singerAcc;
	 */
	

	/*
	 * @FindBy(xpath = "//div[@class='r150xL2Osx8gtBgq']") private WebElement
	 * singerLnk;
	 */
	/*
	 * public WebElement getSingerLnk() { return singerLnk; }
	 */
	/*
	 * public void clickSingerName() { singerLnk.click();
	 * 
	 * }
	 */
	
}
