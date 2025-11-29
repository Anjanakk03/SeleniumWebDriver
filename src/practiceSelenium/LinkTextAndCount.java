package practiceSelenium;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextAndCount 
{
 ChromeDriver driver;
 @Before
 public void setup()
 {
	 driver =new ChromeDriver();
	 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
     driver.manage().window().maximize();
 }
 @Test
 public void linkcountAndText()
 {
	 List<WebElement> links=driver.findElements(By.tagName("a"));
	 System.out.println( "Total number of links are : " +links.size());
	 for(WebElement e:links)
	 {
		 System.out.println("Link is : "+ e.getAttribute("href"));
		 System.out.println("Link Text visible for the user is : "+ e.getText());
	 }
 }
 @After
 public void close() 
 {
	 driver.close();
 }
 
}
