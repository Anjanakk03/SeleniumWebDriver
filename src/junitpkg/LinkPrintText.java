package junitpkg;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class LinkPrintText 
{
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://www.instagram.com/");
	    driver.manage().window().maximize();
	}
   @Test
   public void gettext()  // Print the text content shown for the user from a link
   {
	   List <WebElement> li=driver.findElements(By.tagName("a"));
       for(WebElement e:li)
	   {
		   String Text=e.getText();
		   System.out.println(Text);   
	   }
   }
   @After
   public void close()
   {
	   driver.close();
   }
}
