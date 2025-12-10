package CaseStudy;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;

public class Scenario4 {
	WebDriver driver =null;
	
  @Test
  public void f() throws InterruptedException {
	  driver.findElement(By.xpath("//input[@value='Search']")).click();
	  Alert alt = driver.switchTo().alert();
	  Thread.sleep(1000);
	  alt.accept();
	  
  }
  @BeforeTest
  public void beforeTest() {
	  driver= new EdgeDriver();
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
