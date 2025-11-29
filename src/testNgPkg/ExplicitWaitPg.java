package testNgPkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ExplicitWaitPg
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
		  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30)); //explicit wait import from another class 
		  WebElement ele=driver.findElement(By.xpath("/html/body/div[7]/div[1]/div/div[1]/ul/li[3]/a"));
		  Actions act=new Actions(driver);
		  act.moveToElement(ele).perform();
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[7]/div[1]/div/div[1]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
	      //dynamic and local to a specific element
	  }
	  @AfterTest
	  public void close()
	  {
		  driver.close();
	  }
}
