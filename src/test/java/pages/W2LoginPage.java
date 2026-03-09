package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class W2LoginPage 
{
	WebDriver driver;
	@FindBy(name ="email")
	WebElement uname;
	
	@FindBy(name="password")
	WebElement pwd;
	
	@FindBy(linkText="New Article")
	WebElement newArt;
		
	@FindBy(xpath="//button[contains(text(),'Login')]")
	WebElement loginBtn;
	
	public W2LoginPage(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
	}
	
	//Action
	public void loginIntoApp(String strUser,String StrPwd)
	{
		System.out.println("LOGIN METHOD");
		uname.sendKeys(strUser);
		pwd.sendKeys(StrPwd);
		//Assert.assertFalse(loginBtn.isDisplayed());
		loginBtn.click();
		newArt.click();
		
	}
	

}
