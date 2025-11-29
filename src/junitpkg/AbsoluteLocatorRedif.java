package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteLocatorRedif
{
  ChromeDriver driver;
  @Before
  public void setUp()
  {
	  driver=new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  driver.manage().window().maximize();
  }
  @Test
  public void redLogin()
  {
	  driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("anju");
      driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")).click();
  }
}
