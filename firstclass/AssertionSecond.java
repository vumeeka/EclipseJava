package firstclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionSecond {
	WebDriver driver;
	SoftAssert s_assert;
	@Test
	public void testHardAsserts() {
		driver.get("http://google.com");
		String actualTitle= driver.getTitle();
		String expectedTitle="Google";
		Assert.assertEquals( actualTitle, expectedTitle);
		System.out.println("the title are same");
		
	}
	@Test
	public void testSoftAsserts() {
		s_assert = new SoftAssert();
		driver.get("http://google.com");
		String actualTitle= driver.getTitle();
		String expectedTitle="1Google";
		s_assert.assertEquals( actualTitle, expectedTitle);
		System.out.println("the title are same");
		s_assert.assertAll();
		
	}
	
	@BeforeMethod
	public void invokeBrowser() {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
//		driver.manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
//		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	}
	@AfterMethod
	public void quitBrowser() {
		driver.quit();
	}

}


