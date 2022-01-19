package OrcBizbazar.Testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Orcbizbar.Pages.SignInPage;

public class VerifySignIn1 {
	
	@Test
	public void verifyvalidsignin() 
	{
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://orc.bizbazar.com.np/");
		driver.manage().window().maximize();
		Actions action= new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//*[@id='sw_dropdown_172']/div/a/i"))).build().perform();
		driver.findElement(By.xpath("//*[@id='dropdown_172']/div[2]/a[1]")).click();
		
		SignInPage signin = new SignInPage(driver);
		signin.typeUserEmail("admin12");
		signin.typeUserPassword("123456789");
		
		signin.typeUserSignInButton();
		driver.quit();
	}

}
