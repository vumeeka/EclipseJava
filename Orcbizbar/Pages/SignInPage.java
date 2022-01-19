package Orcbizbar.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/* store all the locators and method of sign in
 * 
 */

public class SignInPage {
	WebDriver driver;
	
	By Email= By.xpath("//*[@id='login_popup2413']");
	By Password= By.xpath("//*[@id='psw_popup2413']");
	By SigninButton= By.xpath("//*[@id='popup2413_login_popup_form_container']/form/div[4]/div[1]/button/span/span");
	
	
	public SignInPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public void typeUserEmail(String uid)
	{
		driver.findElement(Email).sendKeys(uid);
		
	}
	
	public void typeUserPassword(String pass)
	{
		driver.findElement(Password).sendKeys("pass");
		
	}
	public void typeUserSignInButton()
	{
		driver.findElement(SigninButton).click();
		
	}

}


