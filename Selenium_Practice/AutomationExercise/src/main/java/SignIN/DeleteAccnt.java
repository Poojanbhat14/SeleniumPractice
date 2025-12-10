package SignIN;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteAccnt {
	public static void main(String[] args)
	{
		
		WebDriver driver = null;
		driver = new ChromeDriver();
		driver.get("http://google.com");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.automationexercise.com/login");
		driver.navigate().back();
		driver.navigate().forward();
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("preethi14@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("pri1234");
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		driver.findElement(By.xpath("//ul[@class='nav navbar-nav']/li[4]/a")).click();
		
	}
	
}
