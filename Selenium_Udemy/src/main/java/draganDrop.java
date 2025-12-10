import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class draganDrop {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =null;
		 driver = new ChromeDriver();
		 driver.get("https://jqueryui.com/droppable/");
		//System.out.println(driver.findElement(By.tagName("iframe")).getSize());
		//driver.switchTo().frame(0);
		 driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame")));
		 Actions a= new Actions(driver);
	WebElement Source=	 driver.findElement(By.id("draggable"));
	WebElement target=	 driver.findElement(By.id("droppable"));
	
	a.dragAndDrop(Source, target);
	driver.switchTo().defaultContent();
		 
		 

	}
}
