package testNgPkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SantaMonicaRspnscode 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver=new ChromeDriver();
	 driver.get("https://santamonicaedu.in/");
	 driver.manage().window().maximize();
 }
 @Test
 public void testss() throws Exception 
 {
	 List <WebElement> links=driver.findElements(By.tagName("a"));
	 int count=links.size();
	 System.out.println(count);
	 for(WebElement ele:links)
	 {
		 String s=ele.getAttribute("href");
		 URI ob=new URI(s);
		 HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		 int cs=con.getResponseCode();
		 if(cs==404)
		 {
			 System.out.println(s+"-------> failed");
		
		 }
		 else
		 {
			 System.out.println(s+"-------> others");
		 } 
		 
	 }
 }
  
 @AfterTest
 public void close()
 {
	 driver.close();
 }
}
