import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windohandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =null;
		 driver = new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		 driver.findElement(By.cssSelector("a[class='blinkingText']")).click();
		 Set<String> windows= driver.getWindowHandles();
		Iterator<String> it= windows.iterator();
		String ParentID= it.next();
		String ChlidId= it.next();
		 driver.switchTo().window(ChlidId);
		 driver.findElement(By.cssSelector("p[class='im-para red']")).getText();
		 String emID= driver.findElement(By.cssSelector("p[class='im-para red")).getText().trim().split(" ")[4];
		 driver.switchTo().window(ParentID);
		 driver.findElement(By.id("username")).sendKeys(emID);

	}

}
