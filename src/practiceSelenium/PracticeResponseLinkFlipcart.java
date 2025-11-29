package practiceSelenium;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeResponseLinkFlipcart
{
  ChromeDriver driver;
  String W_link="https://www.flipkart.com/";
  @Before 
  public void settings()
  {
	  driver=new ChromeDriver();
	  driver.get(W_link);
	  driver.manage().window().maximize();
  }
 @Test
 public void flipResponse() throws Exception
 {
	 List <WebElement> links=driver.findElements(By.tagName("a"));
	 System.out.println(links.size());
	 for(WebElement ele:links)
	 {
		 String act_link=ele.getAttribute("href");
	     brokenVerify(act_link);
	 }
 }
 private void brokenVerify(String act_link) throws Exception 
 {
   URI ob=new URI(act_link); 
   HttpURLConnection conctn=(HttpURLConnection)ob.toURL().openConnection();
   int res_val=conctn.getResponseCode();
   if(res_val==200)
   {
	   System.out.println(act_link +"------------>Successfull link");
   }
   else if(res_val==404)
   {
	   System.out.println(act_link +" ------------> Broken links");
   }
   else
   {
	   System.out.println(act_link + "------------> others");
   }
 }
 @After
 public void close() 
 {
	driver.close();
 }
}
