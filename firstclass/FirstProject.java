package firstclass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class FirstProject {
	public static void main (String[] args)
	{
	System.setProperty("webdriver.chrome.driver", "D:\\QA\\selenium\\chromedriver.exe");
	WebDriver driver= new ChromeDriver();
	driver.get("https://bishalkarki.com");
	} 

}
