package testScript;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.W2TestBase;
import pages.DeleteArticle;
import pages.EditArticle;
import pages.W2LoginPage;
import pages.W2NewArticle;

public class W2ArticleScript 
{
	WebDriver driver1;
	W2LoginPage w2LoginPage;
	W2NewArticle newArticle;
	EditArticle editArticle;
	DeleteArticle deleteArticle;
	int artNum = 44, artNum1=404;
	String strT;
	
	@BeforeTest
	  public void setup()
	  {
		W2TestBase.initDriver();
		driver1 = W2TestBase.getDriver();
		W2TestBase.openUrl("https://conduit-realworld-example-app.fly.dev/#/login");
		w2LoginPage = new W2LoginPage(driver1); 
		newArticle = new W2NewArticle(driver1);
		editArticle = new EditArticle(driver1);
		deleteArticle = new DeleteArticle(driver1);			
	  }
	
	@Test(priority = 1)
	public void loginTest() 
	{
		System.out.println("LOGIN PAGE");
		w2LoginPage.loginIntoApp("agalya.s@gmail.com", "agalya");
		
	}
	
	@Test(priority = 2)
	public void newArticleTest()
	{
		strT = "Go Lang"+String.valueOf(artNum);
		newArticle.articleInput(strT, "Go Language", "Go Language by Google", "#GoGoogle");
	}
	
	@Test(priority = 3)
	public void EditArticleTest() throws InterruptedException
	{
		strT = "Go Lang"+String.valueOf(artNum1);
		editArticle.updateArticle(strT);
	}
	
	@Test(priority = 4)
	public void DeleteArticleTest() throws InterruptedException
	{
		deleteArticle.removeArticle(strT);
	}
}
