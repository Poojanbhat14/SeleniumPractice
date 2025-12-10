import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkatFooter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =null;
		 driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 System.out.println(driver.findElement(By.tagName("a")).getSize());
		 WebElement Footerdriver= driver.findElement(By.id("gf-BIG"));
		System.out.println( Footerdriver.findElement(By.tagName("a")).getSize());
		
	}

}
