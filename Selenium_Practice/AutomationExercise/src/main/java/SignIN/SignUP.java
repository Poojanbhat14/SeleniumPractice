package SignIN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class SignUP {
	public static void main(String[] args) {
	WebDriver driver = null;
	driver = new ChromeDriver();
	String URL = "https://www.automationexercise.com/login";
	driver.get(URL);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.findElement(By.linkText("Signup / Login")).click();
	String Header= driver.findElement(By.xpath("//div[@class='signup-form']/h2")).getText();
	System.out.println(Header);
	driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Preethi");
	driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("preethi14@gmail.com");
	driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
	System.out.println(driver.findElement(By.xpath("//form[@action='/signup']/p")).getText());
	
	
	System.out.println(driver.findElement(By.xpath("//div[@class='login-form']/h2")).getText());
	System.out.println(driver.findElement(By.xpath("//div[@class='clearfix']/label")).getText());
	driver.findElement(By.id("id_gender2")).click();
	
	driver.findElement(By.id("password")).sendKeys("pri1234");
	System.out.println(driver.findElement(By.xpath("//div[@class='form-group']/label")).getText());
	driver.findElement(By.id("email")).isEnabled();
	WebElement StaticDropDay=driver.findElement(By.id("days"));
	Select drop = new Select(StaticDropDay);
	drop.selectByIndex(12);
	WebElement StaticDropMon= driver.findElement(By.id("months"));
	Select drop2 = new Select(StaticDropMon);
	drop2.selectByVisibleText("June");
	WebElement StaticDropYr= driver.findElement(By.id("years"));
	Select drop3 = new Select(StaticDropYr);
	drop3.selectByValue("2004");
	System.out.println(driver.findElement(By.xpath("//label[@for='newsletter']")).getText());
	driver.findElement(By.id("newsletter")).click();
	System.out.println(driver.findElement(By.xpath("//label[@for='optin']")).getText());
	driver.findElement(By.id("optin")).click();
	driver.findElement(By.id("first_name")).sendKeys("Preethi");
	driver.findElement(By.id("last_name")).sendKeys("Narayana");
	driver.findElement(By.id("company")).sendKeys("Accenture");
	driver.findElement(By.id("address1")).sendKeys("Arekere");
	driver.findElement(By.id("address2")).sendKeys("Bengaluru");
	driver.findElement(By.id("country")).sendKeys("India");
	driver.findElement(By.id("state")).sendKeys("Karnataka");
	driver.findElement(By.cssSelector("input[name='city']")).sendKeys("Bengaluru");
	driver.findElement(By.cssSelector("input[name='zipcode']")).sendKeys("560076");
	driver.findElement(By.id("mobile_number")).sendKeys("3333333");
	driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
	System.out.println(driver.findElement(By.cssSelector("h2[data-qa='account-created']")).getText());

}

	
}
