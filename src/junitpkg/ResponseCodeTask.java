package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodeTask 
{
	ChromeDriver driver;
	String link="https://www.facebook.com/";
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get(link);
	}
   @Test
   public void responsecode() throws Exception
   { 
	   String s=" ";
	   List <WebElement> li=driver.findElements(By.tagName("a")) ;
	   int c=li.size();
	   System.out.println(c);
	   for(WebElement e:li)
	   {
		s=e.getAttribute("href");
	   URI ob=new URI(s);     // from this give in another method
	   HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	   int code= con.getResponseCode();
	   System.out.println(code);	 
	   if(code==200)
	   {
	  	 System.out.println(s +" ------> successful ");
	   }
	   else if(code==404)
	   {
	  	 System.out.println(s+"Not"
	  	 		+ " found");
	   }
	   else
	   {
	  	 System.out.println(s+"Others");
	   }
	  }
   }
   @After
   public void close()
   {
	   driver.close();
   }
}
