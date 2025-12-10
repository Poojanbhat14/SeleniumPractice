package Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sign_UP {
	WebDriver driver =null;
	

	public void main(String[] args) {
		// TODO Auto-generated method stub
		
		  driver = new ChromeDriver();
		  String URL= "https://www.automationexercise.com/login";
		  driver.get(URL);
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		  System.out.println("Title of the link" + driver.getTitle());
	}

}
