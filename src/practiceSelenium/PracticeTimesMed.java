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

public class PracticeTimesMed 
{
  ChromeDriver driver;
  @Before
  public void setups()
  {
	  driver =new ChromeDriver();
	  driver.get("https://www.timesmed.com/");
	  driver.manage().window().maximize();
  }
  @Test
  public void timesmed() throws Exception
  { 
	  driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div[4]/div[2]/div/a/i")).click();
	  driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div[4]/div[2]/div/div/a[1]")).click();
	  driver.findElement(By.xpath("/html/body/div[6]/section/section/div/div/div/div[2]/div/a/div/div")).click();
	  driver.findElement(By.name("User_Name")).sendKeys("hanan");
	  driver.findElement(By.name("Emailid")).sendKeys("Hany123@gmail.com");
	  driver.findElement(By.id("txtPhoneNo")).sendKeys("1324454353");
	  driver.findElement(By.name("Age")).sendKeys("29");
	  driver.findElement(By.xpath("//*[contains(@value,'Male')]"));
	  driver.findElement(By.name("Password")).sendKeys("12345678");
	  driver.findElement(By.name("referral_code")).sendKeys("yy");
	  driver.findElement(By.name("Doc")).click();
	  List <WebElement> links=driver.findElements(By.tagName("a"));
	  System.out.println("Total number of links = "+links.size());
	  for(WebElement l:links)
	  {
		  String ref=l.getAttribute("href");
		  System.out.println(ref);
		  verifyref(ref);
		  Thread.sleep(2000);
		  System.out.println(l.getText());
		
	  }
  }
  private void verifyref(String ref) throws Exception 
  {
	  URI ob=new URI(ref);
	  HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	  int res=con.getResponseCode();
	  if(res==200)
	  {
		  System.out.println(ref +"------------------>Successful link");
	  }
	  else if(res==404)
	  {
		  System.out.println(ref+"-------------------> Broken links");
	  }
	  else
	  {
		 System.out.println(ref+"--------------------> other issues");
	  }
 }
  @After
  public void close()
  {
	  driver.close();
  }
}
