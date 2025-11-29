package webdriverpg;

import org.openqa.selenium.chrome.ChromeDriver;

public class StringPresentOrNot 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
	    driver.manage().window().maximize();
	    String srcContents=driver.getPageSource();	// Get all contents in the current page
	    System.out.println(srcContents);
	    driver.close();
	    if(srcContents.contains("Gmail"))
	    {
	    	System.out.println("Text is present");
	    }
	    else
	    {
	    	System.out.println("Text Present");
	    }
	}
}
