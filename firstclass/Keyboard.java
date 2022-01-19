package firstclass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Keyboard {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
	    WebDriver driver = new ChromeDriver();
	    try {
	     
	      driver.get("https://google.com");

	      
	      driver.findElement(By.name("q")).sendKeys("Bhumika" + Keys.ENTER);
	     
	    } 
	      finally {
	      driver.quit();
	    }
	  }
	
	
}
