package pages;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class DeleteArticle 
{
	WebDriver driver;
	@FindBy(xpath="//button[contains(text(),' Delete Article')]")
	WebElement delArt;
	
	@FindBy(xpath="//button[@class='nav-link ']")
	WebElement gblFeed;
	
	@FindAll({@FindBy(tagName="h1")})
	List<WebElement> chkTag;
	
	
	
	/*@FindAll({@FindBy(how = How.TAG_NAME,using="div.summary_info")})
	List<WebElement> summaryItems; */
	
	public DeleteArticle(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void removeArticle(String strArtTitle)
	{
		delArt.click();
		String parenWin = driver.getWindowHandle();
		
		//Alerts
		Alert simpleArt = driver.switchTo().alert();
		simpleArt.accept();	
		
		//Switch to parent window
		driver.switchTo().window(parenWin);			
		gblFeed.click();	
		
		System.out.println("My Article name is :"+strArtTitle);
		
		//Find Article Name
		for(int i=0; i<chkTag.size(); i++)
		{
			String title = chkTag.get(i).getText();
			System.out.println("Article Found is :"+title);
			
			if(!title.equalsIgnoreCase(strArtTitle))
			{
				System.out.println("Article Deletion is successfull!!");
			}
			
		}
	
		
	}
}
