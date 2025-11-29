package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCounts 
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.facebook.com/");
	  driver.manage().window().maximize();
  }
  @Test
  public void linkcounts()
  {
	  List <WebElement> li=driver.findElements(By.tagName("a"));   // for displaying a list of elements must 
	  int count=li.size();                                         // use list with WebElement type
	  System.out.println("Total number of links = "+count);
	  for(WebElement e:li)
	  {
		  String Link=e.getAttribute("href");
	      System.out.println(Link);
	  }
  }
  @After
  public void close()
  {
	  driver.close();
  }
  
}
