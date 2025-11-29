package practiceSelenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteLocatorsFbPg 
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
  public void fbLog()
  {
	 driver.findElement(By.xpath("html/body/div/div/div[1]/div/div/div/div[2]/div/div[1]/form/div/div/input")).sendKeys("anju");
     driver.findElement(By.xpath("html/body/div/div/div[1]/div/div/div/div[2]/div/div[1]/form/div/div//div/input")).sendKeys("12345");
     driver.findElement(By.xpath("html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[2]/button")).click();
  }
  @After
  public void tearDown()
  {
	  driver.close();
  }
}
