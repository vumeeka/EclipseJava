package firstclass;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;







public class Assertion {
	WebDriver driver;
	
	@Test
	public void testAsserts() {
		driver.get("http://google.com");
		String actualTitle= driver.getTitle();
		String expectedTitle="1Google";
		Assert.assertEquals( actualTitle, expectedTitle);
		System.out.println("the title are same");
		
	}
	
	@BeforeClass
	public void invokeBrowser() {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();

	}
	@AfterClass
	public void quitBrowser() {
		driver.quit();
	}

}
