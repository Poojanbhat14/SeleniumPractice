package SignIN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SignIn {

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
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("preethi");
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("preethi14@gmail.com");
		driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		Assert.assertEquals(driver.findElement(By.xpath("//form[@action='/signup']/p")).getText(), "Email Address already exist!");
		System.out.println(driver.findElement(By.xpath("//div[@class='login-form']/h2")).getText());
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("preethi14@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("pri1234");
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		String label1= driver.findElement(By.xpath("//*[text()=' Logged in as ']")).getText();
		String name= driver.findElement(By.xpath("//i[@class='fa fa-user']/following ::b")).getText();
		System.out.println(label1 + name);
		driver.findElement(By.linkText("/logout")).click();
		
	
	}

}
