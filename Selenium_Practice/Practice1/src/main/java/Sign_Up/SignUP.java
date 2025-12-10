package Sign_Up;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = null;
		driver = new ChromeDriver();
		  String URL= "https://www.automationexercise.com/login";
		  driver.get(URL);
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		  System.out.println("Title of the Link is" + driver.getTitle());
		  Assert.assertEquals("Automation Exercise - Signup / Login", driver.getTitle());
		  driver.findElement(By.linkText( "Signup / Login")).click();
		String Actual=  driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/h2")).getText();
		System.out.println("String is" + Actual);
		String expected= "New User Signup!";
		Assert.assertEquals(Actual, expected);
		  driver.findElement(By.name("name")).sendKeys("priya");
		  driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("ppiya15@gmail.com");
		  driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button")).click();
		/*String Actual3=  driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/p")).getText();
		String Expected3 = "Email Address already exist!";
		if (Actual3 == Expected3)
		{
			System.out.println("Message" + Actual3);
		}*/
		  driver.findElement(By.xpath("//*[@id=\"uniform-id_gender2\"]")).click();
		 driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("123pb");
		 driver.findElement(By.id("days")).sendKeys("4");
		 driver.findElement(By.name("months")).sendKeys("April");
		 driver.findElement(By.id("years")).sendKeys("1989");
		 driver.findElement(By.xpath("//*[@id=\"newsletter\"]")).click();
		 driver.findElement(By.xpath("//*[@id=\"optin\"]")).click();
		 String actual = driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/form/h2/b")).getText();
		 String expected1 ="ADDRESS INFORMATION";
		 System.out.println("Head ine is " + actual);
		 Assert.assertEquals(actual, expected1);
		 driver.findElement(By.xpath("//*[@id=\"first_name\"]")).sendKeys("Pooja");
		 driver.findElement(By.xpath("//*[@name=\"last_name\"]")).sendKeys("Bhat");
		 driver.findElement(By.xpath("//*[@id=\"company\"]")).sendKeys("Accenture");
		 driver.findElement(By.xpath("//*[@id=\"address1\"]")).sendKeys("bengaluru");
		 driver.findElement(By.xpath("//*[@id=\"address2\"]")).sendKeys("karnataka");
		 driver.findElement(By.xpath("//*[@id=\"country\"]")).sendKeys("india");
		 driver.findElement(By.xpath("//*[@id=\"state\"]")).sendKeys("karnataka");
		 driver.findElement(By.xpath("//*[@id=\"city\"]")).sendKeys("sirsi");
		 driver.findElement(By.xpath("//*[@id=\"zipcode\"]")).sendKeys("123445");
		 driver.findElement(By.xpath("//*[@id=\"mobile_number\"]")).sendKeys("1234567890");
		 driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/form/button")).click();
		 String actual2 =driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/h2/b")).getText();
	System.out.println("Message is " + actual2);
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();
	/*String H=driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]/a/text()")).getText();
	System.out.println("The header is " + H );
	String user = driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]/a/b")).getText();
	System.out.println("The user is " + user);*/
	driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a")).click();
	String delete = driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/h2/b")).getText();
	System.out.println("Message is " + delete);
	driver.findElement(By.xpath("//*[@id=\"form\"]/div/div/div/div/a")).click();	}

}
