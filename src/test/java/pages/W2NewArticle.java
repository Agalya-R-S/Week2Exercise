package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class W2NewArticle 
{
	
	WebDriver driver;
	@FindBy(xpath="//input[@name='title']")
	WebElement artTitle;
	
	@FindBy(xpath="//input[@name='description']")
	WebElement artDesc;
	
	@FindBy(xpath="//textarea[@name='body']")
	WebElement artMain;
	
	@FindBy(xpath="//input[@name='tags']")
	WebElement artTags;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement publishArt;
	
	public W2NewArticle(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public void articleInput(String strTitle, String strDesc,String strMain, String strTag)
	{
		artTitle.sendKeys(strTitle);
		artDesc.sendKeys(strDesc);
		artMain.sendKeys(strMain);
		artTags.sendKeys(strTag);
		publishArt.click();
	}
}



