package swtInternshp;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class InternTask5 
{
  WebDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("http://www.automationpractice.pl/index.php");
	  driver.manage().window().maximize();
  }
  @Test
  public void CheckOutTest() throws InterruptedException
  {
	  driver.findElement(By.xpath("//*[@id=\"block_top_menu\"]/ul/li[2]/a")).click();Thread.sleep(2000);
	  driver.findElement(By.xpath("//*[@id=\"categories_block_left\"]/div/ul/li[3]/a")).click();
	  JavascriptExecutor jc=(JavascriptExecutor)driver;
	  jc.executeScript("window.scrollBy(0,350)", "");
	  driver.findElement(By.xpath("//*[@id=\"center_column\"]/ul/li[3]/div/div[1]/div/a[1]")).click();
	  WebElement size=driver.findElement(By.xpath("//*[@id=\"group_1\"]"));
	  Select ob=new Select(size);
	  ob.selectByValue("3");
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//*[@id=\"add_to_cart\"]/button")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//*[@id=\"layer_cart\"]/div[1]/div[2]/div[4]/a")).click();
	  driver.findElement(By.xpath("//*[@id=\"center_column\"]/p[2]/a[1]")).click();
	  driver.findElement(By.xpath("//*[@id=\"email_create\"]")).sendKeys("abcd64ghi@gmail.com");
	  driver.findElement(By.xpath("//*[@id=\"SubmitCreate\"]")).click();
      Thread.sleep(2000);
	  driver.findElement(By.name("customer_firstname")).sendKeys("abcdf");
	  driver.findElement(By.xpath("//*[@id=\"customer_lastname\"]")).sendKeys("eg");
	  driver.findElement(By.xpath("//*[@id=\"passwd\"]")).sendKeys("123456");
	  WebElement days=driver.findElement(By.xpath("//*[@id=\"days\"]"));
	  Select ob1=new Select(days);
	  ob1.selectByValue("5");
	  WebElement month=driver.findElement(By.xpath("//*[@id=\"months\"]"));
	  Select ob2=new Select(month);
	  ob2.selectByValue("3");
	  WebElement yr=driver.findElement(By.xpath("//*[@id=\"years\"]"));
	  Select ob3=new Select(yr);
	  ob3.selectByValue("2000");
	  driver.findElement(By.xpath("//*[@id=\"submitAccount\"]")).click();
	  driver.findElement(By.xpath("//*[@id=\"address1\"]")).sendKeys("ghfjhsjag");
	  driver.findElement(By.xpath("//*[@id=\"city\"]")).sendKeys("jhgsjh");
	  WebElement state=driver.findElement(By.xpath("//*[@id=\"id_state\"]"));
	  Select ob4=new Select(state);
	  ob4.selectByValue("4");
	  driver.findElement(By.xpath("//*[@id=\"postcode\"]")).sendKeys("56484");
	  WebElement cntry=driver.findElement(By.xpath("//*[@id=\"id_country\"]"));
	  Select ob5=new Select(cntry);
	  ob5.selectByValue("21");
	  jc.executeScript("window.scrollBy(0,350)", "");
	  driver.findElement(By.xpath("//*[@id=\"phone\"]")).sendKeys("2436457658");
	  driver.findElement(By.xpath("//*[@id=\"phone_mobile\"]")).sendKeys("24136547560");
	  driver.findElement(By.xpath("//*[@id=\"alias\"]")).sendKeys("wet");
	  driver.findElement(By.xpath("//*[@id=\"submitAddress\"]")).click();
	  jc.executeScript("window.scrollBy(0,350)", "");
	  driver.findElement(By.xpath("//*[@id=\"center_column\"]/form/p/button")).click();
	  driver.findElement(By.xpath("//*[@id=\"uniform-cgv\"]")).click();
	  driver.findElement(By.xpath("//*[@id=\"form\"]/p/button")).click();
	  driver.findElement(By.xpath("//*[@id=\"HOOK_PAYMENT\"]/div[2]/div/p/a")).click();
	  driver.findElement(By.xpath("//*[@id=\"cart_navigation\"]/button")).click();
	  WebElement msg=driver.findElement(By.xpath("//*[@id=\"center_column\"]/p[1]"));
	  System.out.println("Current page text is ----->  "+msg.getText());
	}
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
