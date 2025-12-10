package Sign_Up;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Login2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = null;
		driver = new ChromeDriver();
		  String URL= "https://www.automationexercise.com/login";
		  driver.get(URL);
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		  driver.findElement(By.linkText( "Signup / Login")).click();
String head =driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/h2")).getText();
System.out.println("Header is " + head);
String headgiven = "Login to your account";
Assert.assertEquals(head, headgiven);
driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("opiya15@gmail.com");
driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("123pb");
driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button")).click();
	String warn=driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[1]/div[1]/form/p")).getText();
	System.out.println(warn);
	}

}
