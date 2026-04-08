package com.comcast.crm.objectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SongsPage {

	WebDriver driver;

	public SongsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@data-testid='tracklist-row']//a[@data-testid='internal-track-link']")
	private List<WebElement> songsName;

	public List<WebElement> getSongsName() {
		return songsName;
	}

}
