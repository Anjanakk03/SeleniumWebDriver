
package testNgPkg;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IndianCoffeeHouse 
{
  ChromeDriver driver;
  @BeforeTest
  public void Setup()
  {
	 driver=new ChromeDriver();
	 driver.get("https://www.indiancoffeehouse.com/");
	 driver.manage().window().maximize();
			
  }
  @Test
  public void coffeTest()
  {
	  WebElement lg=driver.findElement(By.xpath("/html/body/section[1]/div/div/div/div/a/img"));
	  System.out.println(lg.isDisplayed());
	  WebElement wh=driver.findElement(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[2]/a"));
	  Actions act=new Actions(driver); 
	  act.click(wh).perform();
	  WebElement ab= driver.findElement(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[2]/ul/li[1]/a"));
	  act.moveToElement(ab).perform();
	  act.click(ab).perform();
	  System.out.println(driver.getTitle());
	  WebElement cnct=driver.findElement(By.xpath("/html/body/footer/div/div/div[2]/a[7]/li"));
	 
	  JavascriptExecutor js=(JavascriptExecutor)driver;    //scroll down action handling
	  js.executeScript("window.scrollBy(0,250)","");
	  
	  cnct.click();
	  driver.findElement(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[1]/a")).click();
	  js.executeScript("window.scrollBy(0,250)","");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[1]/div/div[1]/input")).sendKeys("abcd");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[1]/div/div[2]/input")).sendKeys("6565858867");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[1]/div/div[3]/input")).sendKeys("kannur");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[1]/div/div[4]/input")).sendKeys("kerala");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[1]/div/div[5]/button")).click();
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[3]/div/div[1]/input")).sendKeys("hagsdf");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[3]/div/div[2]/input")).sendKeys("dsfdgdfh");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[3]/div/div[3]/input")).sendKeys("hwgkejf");
	  driver.findElement(By.xpath("/html/body/section[2]/div/div/div[3]/div/div[4]/button")).click();
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
