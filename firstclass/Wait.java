package firstclass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Wait {
	public static void main(String[] args) {
		implicitWait();
		explicitWait();
		
	}
	
	private static void implicitWait() {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\ChromeDriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.get("https://www.google.com/");
		
		}
	
	private static void explicitWait() {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\ChromeDriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.bishalkarki.com/");
		WebDriverWait wait= new WebDriverWait(driver, 20);
		WebElement about;
		about=  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='menu-item-157']/a/span")));
		about.click();;
		driver.quit();
		
		
		
		
		
	}
	
	

}
