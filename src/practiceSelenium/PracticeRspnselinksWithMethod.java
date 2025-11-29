package practiceSelenium;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeRspnselinksWithMethod 
{
 ChromeDriver driver;
 String link="https://register.rediff.com/register/register.php?FormName=user_details";
 @Before
 public void setup()
 {
	 driver= new ChromeDriver();
	 driver.get(link);
	 driver.manage().window().maximize();
 }
 @Test
 public void ResponseLinks() throws Exception 
 {
	 List<WebElement> links=driver.findElements(By.tagName("a"));
	 int c=links.size();
	 System.out.println("Total number of links are : "+ c);
	 for(WebElement e:links)
	 {
		 String ref=e.getAttribute("href");
		 verifyRs(ref);
	 }
 }
 private void verifyRs(String ref) throws Exception   
 {
	URI ob=new URI(ref);
	HttpURLConnection connectn=(HttpURLConnection)ob.toURL().openConnection();
	int code=connectn.getResponseCode();
	if(code==200)
	{
		System.out.println(ref+ " -----------> successfull link");
	}
	else if(code==404)
	{
		System.out.println(ref+ " -----------> broken link");
	}
	else
	{
		System.out.println(ref +" -----------> others");
	}
 }
}
