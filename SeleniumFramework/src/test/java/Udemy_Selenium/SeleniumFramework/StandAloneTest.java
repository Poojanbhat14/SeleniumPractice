package Udemy_Selenium.SeleniumFramework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {
	
	public static void main(String[] args) {
		
		//WebDriverManager.chromiumdriver().setup();
		WebDriver driver= null;
				driver=new ChromeDriver();
				
				String ProName= "ZARA COAT 3";
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("pavana@gmil.com");
		driver.findElement(By.id("userPassword")).sendKeys("Pavana@1234");
		driver.findElement(By.id("login")).click();
		//driver.switchTo().alert().accept();
		
		List <WebElement> Products= driver.findElements(By.cssSelector(".mb-3"));
		WebElement Prod=Products.stream().filter(Product->Product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
		
		Prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#toast-container")));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		List <WebElement> CartProds=driver.findElements(By.cssSelector("[class='cartSection'] h3"));
		Boolean match=CartProds.stream().anyMatch(CartProd->CartProd.getText().equals("ProName"));
		Assert.assertTrue(match);
	}

}
