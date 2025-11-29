package webdriverpg;

import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookTitleVerification 
{
	public static void main(String[] args)
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
	    driver.manage().window().maximize();
	    String expectedRslt="Facebook-log in or sign up";
	    String s=driver.getTitle();
	    if(expectedRslt.equals(s))
	    {
	    	System.out.println("pass");
	    }
	    else 
	    {
	    	System.out.println("failed");
	    }
	    String src=driver.getPageSource();
	    String check="Log in";
	    if(src.contains(check))
	    {
	    	System.out.println("Text is present");
	    }
	    else 
	    { 
	    	System.out.println("Text Not Present");
	    }
	    
	    driver.close();
	    driver.quit();
	}

}
