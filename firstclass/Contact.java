package firstclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Contact {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\ChromeDriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://bishalkarki.com");
		/*driver.findElement(By.xpath("//*[@id='menu-item-156']/a/span")).click();*/
		driver.findElement(By.id("menu-item-156")).click();
	}

}
