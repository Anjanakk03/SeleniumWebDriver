package junitpkg;

import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Task1 
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://keralaproperty.in/");
	  driver.manage().window().maximize();
  }
  @Test
  public void property() throws Exception
  {
//Total number of links and display the links
	 
	 List<WebElement> li=driver.findElements(By.tagName("a"));
     System.out.println("Total number of links are : "+ li.size());
     for(WebElement ele:li)
	  {
    	 String ref=ele.getAttribute("href");
	  	 System.out.println(ref);
	  }
//Locate the fields and enter Credentials
	  
      driver.findElement(By.xpath("/html/body/header/div[1]/div/a[1]")).click();
	  driver.findElement(By.xpath("//input[contains(@name,'ulogin')]")).sendKeys("anjana123kbm@gmail.com");
	  driver.findElement(By.xpath("//input[contains(@name,'upass')]")).sendKeys("123456");
	  driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/input[2]")).click();
	  Thread.sleep(3000);
//Verify the URL after successful login
     
	  String exp="https://keralaproperty.in/member/myhome/";
      String act=driver.getCurrentUrl();
      System.out.println("-----------------------------");
      System.out.println("Actual URL is :"+ act);
      Thread.sleep(3000);
      if(exp.equals(act))
      {
    	  System.out.println("Successful! Direct to My home Page");
      }
      else
      {
    	  System.out.println("Others");
      }
//Print Title of the page
  
     String s= driver.getTitle();   
     System.out.println("Page title is :"+ s);
     Thread.sleep(3000);
     WebElement lg=driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img"));
     if(lg.isDisplayed())         //verify logo present or not
     {
    	 System.out.println("LOGO present");
     }
     else
     {
    	 System.out.println("not present");
     }
     lg.click();
//Handle drop downs  
     
     WebElement w=driver.findElement(By.xpath("//select[contains(@name,'saledistrict')]"));
     Select ob=new Select(w);
     ob.selectByValue("8");
     WebElement e=driver.findElement(By.id("salecategory"));
     Select o=new Select(e);
     o.selectByValue("4");
//Locate the elements and pass values
     
     driver.findElement(By.id("sale_locality")).sendKeys("Kannur");
     Thread.sleep(3000);     
  }
  
  @After
  public void close()
  {
	  driver.close();
  }
}
