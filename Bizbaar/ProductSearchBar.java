package Bizbaar;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductSearchBar {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://orc.bizbazar.com.np/");
//		WebElement SearchBar = driver.findElement(By.xpath("//*[@id='search_input']"));
//		SearchBar.click();
//		SearchBar.sendKeys("clothes");
		driver.findElement(By.xpath("//*[@id='search_input']")).sendKeys("%" + Keys.ENTER);
	}

}
