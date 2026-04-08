package com.spotify.mockTest;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.Login;
import com.comcast.crm.objectRepository.SingersPage;
import com.comcast.crm.objectRepository.SongsPage;
import com.comcast.crm.objectRepository.WelcomePage;

public class SpotifyApplication extends BaseClass {

	@Test(dataProvider = "singer")
	public void createSpotify(String singerName) throws Throwable {

		HomePage hp = new HomePage(driver);

		hp.clicksearchFld();

		hp.searchSingerAndPressEnter(singerName);
		try {
		    driver.findElement(By.id("onetrust-accept-btn-handler")).click();
		    Thread.sleep(2000);
		} catch (Exception e) {
		    System.out.println("No cookie popup");
		}
		((org.openqa.selenium.JavascriptExecutor) driver)
		.executeScript(
		    "let e = document.getElementById('onetrust-policy-text'); if(e) e.remove();"
		);
		
		
		//click on singer profile
		driver.findElement(By.xpath("//section[@data-testid='artists-search-entity-shelf' and contains(.,'Artist') and contains(.,'"+singerName+"')]//a[contains(.,'"+singerName+"')]")).click();
		Thread.sleep(2000);
		
		// open excel
		FileInputStream fis = new FileInputStream("./testdata/Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);

		// Create sheet with singer name
		Sheet sh = wb.createSheet(singerName);

		// Header row (optional but good)
		sh.createRow(0).createCell(0).setCellValue("Song Name");
		sh.getRow(0).createCell(1).setCellValue("Views");

		int rowIndex = 1; // start after header
	
		// store all songs in row wise
	List<WebElement>psongs=driver.findElements(By.xpath("//div[@class='eaxF79s4oV8I2CPQ']//div[@data-testid='tracklist-row']"));
	
	for(WebElement psong:psongs) {
		
		
		String songname= psong.findElement(By.xpath(".//a[@data-testid='internal-track-link']")).getText();
		String songview= psong.findElement(By.xpath(".//div[@class='F_VvNCRKZ2cKj1a9']")).getText();
		System.out.println("song name is== "+songname + " view count is "+ songview);
		sh.createRow(rowIndex).createCell(0).setCellValue(songname);
	    sh.getRow(rowIndex).createCell(1).setCellValue(songview);
	    
	    rowIndex++;
	}
	
	FileOutputStream fos= new FileOutputStream("./testdata/Book1.xlsx");
	wb.write(fos);
	wb.close();
	
	driver.close();
	
		
		}
	
	
	@DataProvider
	public Object[][] singerNames(){
		
		Object[][] obj= new Object[3][1];
		
		obj[0][0]= "Sanjith Hegde";
		obj[1][0]="Vijay Prakash";
		obj[2][0]="Arjun Janya";
		
		return obj;
		
	}
	}

	


