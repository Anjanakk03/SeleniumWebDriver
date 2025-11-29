package practiceSelenium;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class REsponselinkPinterest 
{
WebDriver driver;
@BeforeTest
public void setup()
{
driver=new ChromeDriver();
driver.get("https://in.pinterest.com/");
driver.manage().window().maximize();
}
@Test
public void tests() throws URISyntaxException, MalformedURLException, IOException
{
ArrayList<WebElement> li= (ArrayList<WebElement>) driver.findElements(By.tagName("a"));	
int count=li.size();
System.out.println(count);
for(WebElement w:li)
{
 String s=w.getAttribute("href");
 URI ob=new URI(s);
 HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
 int c=con.getResponseCode();
 if(c==200)
 {
	 System.out.println(li +"-------> link is successful");
 }
 else
 {
	 System.out.println(li+ "-------> Others");
 }
}
}
@AfterTest
public void close()
{
 driver.close();	
}
}
