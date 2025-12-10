package CaseStudy;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Scenario2 {
	private static final String FleUtils = null;
	private static final String OtputType = null;
	WebDriver driver =null;
  @Test
  public void f() {
	  driver.findElement(By.linkText("SignIn")).click();
	  driver.findElement(By.id("userName")).sendKeys("lalitha");
	  driver.findElement(By.cssSelector("input#password")).sendKeys("Password123");
	  driver.findElement(By.cssSelector("input[value='Login']")).click();
	  driver.findElement(By.linkText("OrderDetails")).click();
	 // File SrcFile = ((TakesScreenshot)driver).getScreenshotAs(OtputType.FILE);
	 // FleUtils.copyFile(SrcFile,new File("D:\\Selenium with Java\\Selenium_case_Study\\ScreenShot.png"));
	  
  }
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  String URL= "https://lkmdemoaut.accenture.com/TestMeApp/fetchcat.htm";
	  driver.get(URL);
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
  }

  @AfterTest
  public void afterTest() {
  }

}
