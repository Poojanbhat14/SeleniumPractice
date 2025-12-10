package Sign_Up;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LoginPage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver= null;
       driver= new ChromeDriver();
       driver.navigate().to("https://www.amazon.in/");
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
      /* driver.findElement(By.className("a-button-text")).click();
       Actions builder =new Actions(driver);*/
  String S=driver.findElement(By.className("nav-line-1 nav-progressive-content")).getText();
      System.out.println(S);
       driver.findElement(By.linkText("Hello, sign in")).click();
       
       
	}

}
