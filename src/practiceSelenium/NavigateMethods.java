package practiceSelenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver =new ChromeDriver();
	  driver.navigate().to("https://www.facebook.com/");  //here the to() method is same as get method
	  driver.manage().window().maximize();
  }
  @Test
  public void testing() throws Exception
  {
	  driver.navigate().refresh();  //refresh the page
	  Thread.sleep(2000);
	  driver.navigate().forward(); //click forward arrow on top left of the page
	  driver.findElement(By.id("email")).sendKeys("Anju123@gamil.com");
      driver.findElement(By.id("pass")).sendKeys("123344");
      driver.findElement(By.name("login")).click();
      driver.navigate().back();   //clicks backward arrow on top left of the page
  }
  @After
  public void closed()
  {
	  driver.close();
  }
}