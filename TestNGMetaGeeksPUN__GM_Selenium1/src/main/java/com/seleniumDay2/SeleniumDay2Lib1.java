package com.seleniumDay2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
public class SeleniumDay2Lib1 {
  WebDriver driver;
  
  public void init(WebDriver driver) {
	  this.driver=driver;
  }
  
  public String Launch_OcartLogin() {
	  driver.get("https://awesomeqa.com/ui/index.php?route=account/login");
	  String LoginPageTitle=driver.getTitle();
	  return  LoginPageTitle;
  }
  
  public String Perform_Login_Valid(String email,String password) throws InterruptedException  {
	 driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
	 //driver.findElement(By.xpath("//input[@id='input-email']").sendKeys("//input[@id='input-password']")); valid without parameters String email
	 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
	 driver.findElement(By.xpath("//input[@type='submit']")).click();
	 String confirmationMessage=driver.findElement(By.xpath("//h2[contains(text(),'My Orders')]")).getText();
 Thread.sleep(4000);
 Actions act=new Actions(driver);
 WebElement el=driver.findElement(By.xpath("//*[@id=\'top-links\']/ul/li[2]/a/i"));
 act.moveToElement(el).click().build().perform();
// Thread.sleep(2000);
driver.findElement(By.xpath("//*[@id=\'top-links\']/ul/li[2]/ul/li[5]/a")).click();
// el1.click();
// Thread.sleep(3000);
	 return confirmationMessage;
  }
//  
  public String Perform_Login_Invalid(String email1,String password1)  {
	  driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email1);
		 //driver.findElement(By.xpath("//input[@id='input-email']").sendKeys("//input[@id='input-password']")); valid without parameters String email
		 driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password1);
		 driver.findElement(By.xpath("//input[@type='submit']")).click();
		 String confirmationMessage=driver.findElement(By.xpath("//div[@class='alert-danger alert-dismissible']")).getText();
		 return confirmationMessage;
	  
  }


}
