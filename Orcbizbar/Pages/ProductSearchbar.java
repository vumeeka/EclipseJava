package Orcbizbar.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class ProductSearchbar {
	WebDriver driver;
	
	By SearchBar = By.xpath("//*[@id='search_input']");
	
	
	
	public ProductSearchbar(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void typeUserSearchbar(String searchitems)
	{
		driver.findElement(SearchBar).sendKeys(searchitems + Keys.ENTER);
		
	}

}
