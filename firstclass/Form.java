package firstclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.*;
import org.openqa.selenium.WebElement;


public class Form {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://bishalkarki.com");
		
		WebElement contact= driver.findElement(By.xpath("//*[@id=\'menu-item-156\']/a/span"));
		contact.click();
		WebElement firstName= driver.findElement(By.id("wpforms-146-field_0"));
		WebElement lastName= driver.findElement(By.id("wpforms-146-field_0-last"));
		WebElement email= driver.findElement(By.id("wpforms-146-field_1"));
		WebElement comments= driver.findElement(By.id("wpforms-146-field_2"));
		WebElement submit= driver.findElement(By.id("wpforms-submit-146"));
		
		
		firstName.sendKeys("bhumika");
		lastName.sendKeys("ghimire");
		email.sendKeys("abc@gmail.com");
		comments.sendKeys("hello");
		submit.click();
		
		
		
		
				
	}
}

	


