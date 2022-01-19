package OrcBizbazar.Testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Orcbizbar.Pages.ProductSearchbar;


public class ProductSearchBarTestCases {
	@Test
	public void productSearchbar() 
	{
			System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://orc.bizbazar.com.np/");
			
			ProductSearchbar Searchbar = new ProductSearchbar(driver);
			Searchbar.typeUserSearchbar("woolean");
			
			driver.quit();

}
}
	
