package testcases;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import utilities.ReadXlsData;

public class MyFirstTestFW extends BaseTest{
	@Test(dataProviderClass=ReadXlsData.class,dataProvider="bvtdata")
	public static void LoginTest(String username,String password) throws InterruptedException {
	
	driver.findElement(By.linkText(Loc.getProperty("signin_link"))).click(); //locators--properties
	Thread.sleep(2000);
	driver.findElement(By.id(Loc.getProperty("email_filed"))).sendKeys("username");
	
	driver.findElement(By.xpath(Loc.getProperty("next_button"))).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath(Loc.getProperty("password_field"))).sendKeys("passwordpassword");
	driver.findElement(By.xpath(Loc.getProperty("login_next_button"))).click();
	Thread.sleep(2000);
	
	
	try {
		Thread.sleep(2000);
	    WebElement element = driver.findElement(By.xpath(Loc.getProperty("skip_for_now")));
	    element.click();
	} catch (NoSuchElementException e) {
	    System.out.println("Element not present, moving ahead...");
	}
	

			
}

	
}

