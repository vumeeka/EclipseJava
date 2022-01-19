package Bizbaar;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class SignIn {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://orc.bizbazar.com.np/");
		driver.manage().window().maximize();
		Actions action= new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//*[@id='sw_dropdown_172']/div/a/i"))).build().perform();
		driver.findElement(By.xpath("//*[@id='dropdown_172']/div[2]/a[1]")).click();
		WebElement email= driver.findElement(By.xpath("//*[@id='login_popup2413']"));
		email.sendKeys("vumeeka.ghimire5@gmail.com");
		WebElement password= driver.findElement(By.xpath("//*[@id='psw_popup2413']"));
		password.sendKeys("12345678");
		WebElement submit =driver.findElement(By.xpath("//*[@id='popup2413_login_popup_form_container']/form/div[4]/div[1]/button/span/span"));
		submit.click();
		System.out.println("success");
		driver.quit();
		
		
		
		
		
		
		
		
		
	}

}
