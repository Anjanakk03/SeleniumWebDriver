package testNgPkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ImplicitWaitEbayTask 
{
  ChromeDriver driver;
  @BeforeTest
  public void set()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.ebay.com/");
	  driver.manage().window().maximize();
  }
  @Test
  public void eBay()
  {
	  WebElement elec=driver.findElement(By.xpath("/html/body/div[7]/div[1]/div/div[1]/ul/li[3]/a"));
	  Actions act=new Actions(driver);
	  act.moveToElement(elec).perform();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));  //implicit wait dynamic ,and global so it is common for all code
	  driver.findElement(By.xpath("/html/body/div[7]/div[1]/div/div[1]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a")).click();
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
