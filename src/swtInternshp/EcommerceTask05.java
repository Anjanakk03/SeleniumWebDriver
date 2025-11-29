package swtInternshp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EcommerceTask05
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("http://www.automationpractice.pl/index.php");
	  driver.manage().window().maximize();
  }
  @Test
  public void eCommerceTest()
  {
	  driver.findElement(By.xpath("/html/body/div/div[2]/div/div[3]/div/div/div/div[2]/div[1]/span[2]/img")).click();
	  driver.findElement(By.xpath("/html/body/div/div[2]/div/div[3]/div/div/div/div[4]/form/div/div[3]/div[1]/p/button")).click();//add cart
   driver.findElement(By.xpath("//*[@id=\"layer_cart\"]/div[1]/div[2]/div[4]/a/span")).click(); //proced to chkout  
  }
  
	
}
