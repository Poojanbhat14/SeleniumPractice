package CaseStudy;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario5 {
	WebDriver driver = null;
	
  @Test
  public void f() {
	  driver = new ChromeDriver();
	  String url= "https://blazedemo.com/index.php";
			  driver.get(url);
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	  Select From =new Select(driver.findElement(By.name("fromPort")));
	  From.selectByVisibleText("Mexico City");
	  Select To = new Select(driver.findElement(By.name("toPort")));
	  To.selectByVisibleText("London");
	  driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
	  driver.findElement(By.xpath("//input[@value='Choose This Flight']")).click();
	  driver.findElement(By.id("inputName")).sendKeys("Selnium");
	  driver.findElement(By.id("address")).sendKeys("123Right");
	  driver.findElement(By.id("city")).sendKeys("Benagluru");
	  driver.findElement(By.id("state")).sendKeys("karnataka");
	  driver.findElement(By.id("zipCode")).sendKeys("1234");
	  Select Ctype = new Select(driver.findElement(By.name("cardType")));
	  Ctype.selectByVisibleText("Visa");
	  driver.findElement(By.id("creditCardNumber")).sendKeys("12345678");
	  driver.findElement(By.id("creditCardMonth")).sendKeys("12");
	  driver.findElement(By.id("creditCardYear")).sendKeys("2024");
	  driver.findElement(By.id("nameOnCard")).sendKeys("Selcase");
	  driver.findElement(By.id("rememberMe")).click();
	  driver.findElement(By.xpath("//input[@value='Purchase Flight']")).click();
	  Assert.assertEquals("BlazeDemo Confirmation", driver.getTitle());
	  driver.close();
  }
}
