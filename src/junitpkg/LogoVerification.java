package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoVerification 
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  
  }
  @Test
  public void display()
  {
	  WebElement lg=driver.findElement(By.xpath("//img[contains(src,'')]"));
	  boolean b= lg.isDisplayed();
	  if(b==true)
	  {
		  System.out.println("Logo is present");
	  }
	  else
		  System.out.println("logo is not present");
  }
  @After
  public void close()
  {
	   driver.close();
  }
  
  
  
}
