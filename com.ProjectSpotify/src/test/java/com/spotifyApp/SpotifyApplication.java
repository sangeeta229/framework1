package com.spotifyApp;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.Login;
import com.comcast.crm.objectRepository.SingersPage;
import com.comcast.crm.objectRepository.SongsPage;
import com.comcast.crm.objectRepository.WelcomePage;
import com.crm.generic.webdriverUtility.WebdriverUtility;

public class SpotifyApplication extends BaseClass {

	@Test(dataProvider = "singer")
	public void createSpotify(String singerName, int colIndex) throws Throwable {

		HomePage hp = new HomePage(driver);

		hp.clicksearchFld();

		hp.searchSingerAndPressEnter(singerName);
		
		SingersPage sp=new SingersPage(driver);
		sp.getSingerAcc().click();
		sp.getParsinger().click();
		//wlib.scrollToElement(driver, sp.getSingerAcc());
		
		//div[@id='card-subtitle-spotify:artist:1plObTufEAfeL1hk8Qz24v-0']/parent::div[@class='e-10180-card__column e-10180-card__interactive']/descendant::span[contains(text(),'Sanjith Hegde')]

//		//click on singer profile
//		driver.findElement(By.xpath("//section[@data-testid='artists-search-entity-shelf' and contains(.,'Artist') and contains(.,'"+singerName+"')]//a[contains(.,'"+singerName+"')]")).click();
//		Thread.sleep(2000);
//		
		
		//Thread.sleep(2000);
//		SingersPage sp = new SingersPage(driver);
//		sp.clickSingerAcc();

		// //div[@class='e-10180-legacy-list-row__header' and contains(.,'Follow') and
		// contains(.,'Artist')]
		// sp.clickSingerName();
//
//		SongsPage ss = new SongsPage(driver);
//		List<WebElement> topSongs = ss.getSongsName();
//
//		for (int i = 0; i <= 3 && i < topSongs.size(); i++) { // ✅ FIXED
//
//			String songName = topSongs.get(i).getText();
//
//			elib.setDataIntoExcel("songs", i + 2, colIndex, songName);
//
//			System.out.println("Song: " + songName);
//		}
	}

	@DataProvider(name = "singer")
	public Object[][] singers() throws Throwable {

		Object[][] obj = new Object[3][2];

		obj[0][0] = elib.getDataFromExcel("spotify1", 3, 0);
		obj[0][1] = 1;

		obj[1][0] = elib.getDataFromExcel("spotify1", 3, 1);
		obj[1][1] = 2;

		obj[2][0] = elib.getDataFromExcel("spotify1", 3, 2);
		obj[2][1] = 3;
		return obj;
	}

}
