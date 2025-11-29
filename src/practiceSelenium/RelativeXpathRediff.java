package practiceSelenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathRediff
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver =new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  driver.manage().window().maximize();
  }
  @Test
  public void relativeReddiff()
  {
	  driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("Anju");
	  driver.findElement(By.xpath("//*[contains(@name,'login')]")).sendKeys("anj123");
	  driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]")).click();
  }
  @After
  public void down()
  {
	  driver.close();
  }
  
}
