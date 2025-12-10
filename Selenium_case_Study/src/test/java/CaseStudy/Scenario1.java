package CaseStudy;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class Scenario1 {
	WebDriver driver =null;
  @Test
  public void f() {
	  System.out.println("title of the URL is " + driver.getTitle());
	  Assert.assertEquals("Demo Web Shop", driver.getTitle());
	  driver.findElement(By.xpath("//a[@class='ico-register']")).click();
	  driver.findElement(By.id("gender-female")).click();
	  driver.findElement(By.id("FirstName")).sendKeys("selenium");
	  driver.findElement(By.id("LastName")).sendKeys("caseStudy");
	  driver.findElement(By.xpath("//input[@name='Email']")).sendKeys("seleniumcase1@gmail.com");
	  driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Sel123");
	  driver.findElement(By.id("ConfirmPassword")).sendKeys("Sel123");
	  driver.findElement(By.xpath("//input[@value='Register']")).click();
	  driver.findElement(By.xpath("//a[@class='ico-logout']")).click();
	  
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  String URL= "https://demowebshop.tricentis.com/";
	  driver.get(URL);
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
  }

  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
