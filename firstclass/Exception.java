package firstclass;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Exception {
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://bishalkarki.com");
		Thread.sleep(2000);
		WebElement About= driver.findElement(By.xpath("//*[@id='menu-item-157']/a/span"));
		About.click();
		driver.navigate().back();
		Thread.sleep(5000);
		try {
		About.click();
		}
		catch(StaleElementReferenceException e)
		{
			About= driver.findElement(By.xpath("//*[@id='menu-item-157']/a/span"));
			About.click();
			
		}
	}
	
	
	

}
