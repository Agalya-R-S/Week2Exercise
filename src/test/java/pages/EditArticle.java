package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditArticle
{
	//WebDriver driver;
	@FindBy(xpath="//a[text()=' Edit Article']")
	WebElement editArt;
	
	@FindBy(xpath="//input[@name='title']")
	WebElement artTitle;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement updateArt;
	
	public EditArticle(WebDriver driver)
	{
		//this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void updateArticle(String strTitle) throws InterruptedException
	{
		editArt.click();
		artTitle.clear();
		artTitle.sendKeys(strTitle);
		updateArt.click();
		Thread.sleep(2000);
		//Webdriver wait;
	}
}
