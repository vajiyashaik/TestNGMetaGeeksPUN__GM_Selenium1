package com.sselenium.day2Scripts;

import org.testng.annotations.Test;

import com.seleniumDay2.SeleniumDay2Lib1;

import junit.framework.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class SeleniumDay2Lib1_S1 {
	//class objects
	WebDriver driver=new ChromeDriver();
	SeleniumDay2Lib1 sd2lib=new SeleniumDay2Lib1();
	//Expected data
	String ExpStr="My Account";
	
	
	@Test(priority=1)
	public void Test_Launch_Validate() throws InterruptedException{
		sd2lib.init(driver);
		sd2lib.Launch_OcartLogin();
		Thread.sleep(2000);
		String ActStr=sd2lib.Perform_Login_Valid("gayatrimis2@gmail.com","gayatrimis2@gmail.com");
		Thread.sleep(2000);
		System.out.println(ActStr);
		//Assert.assertEquals(ExpStr, ActStr);
	}
	
	
//  @Test(priority=2)
//  public void Test_Login_Validate() throws InterruptedException {
//  sd2lib.init(driver);
////	  sd2lib.Launch_OcartLogin();
//	  Thread.sleep(3000);
//	  String ActStr=sd2lib.Perform_Login_Valid("gayatrimis2@gmail.com","gayatrimis2@gmail.com");
//	  
//	  Assert.assertEquals(ExpStr, ActStr);
//	  Actions act=new Actions(driver);
//	  WebElement el=driver.findElement(By.xpath("//*[id='))
//  }
	@Test(priority=2)
	public void Test_Login_Invalid_Validate() throws InterruptedException{
		  
		String ActError=sd2lib.Perform_Login_Invalid("c1135","5573");
				 Assert.assertEquals(ExpStr, ActError);
	}
}
