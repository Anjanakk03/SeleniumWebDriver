package practiceSelenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class FlipcartLocators 
{
  EdgeDriver driver;
  @Before
  public void setup()
  {
	  driver=new EdgeDriver();
	  driver.get("https://www.flipkart.com/");
	  driver.manage().window().maximize();
  }
  
  @Test
  public void FlipLocator()
  {
	  driver.findElement(By.xpath("//*[contains(@name,'q')]")).sendKeys("bags");
  }
  @After
  public void close()
  {
	  driver.close();
  }
}
