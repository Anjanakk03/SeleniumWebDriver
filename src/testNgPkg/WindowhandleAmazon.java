package testNgPkg;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowhandleAmazon
{
	ChromeDriver driver;
	  @BeforeTest
	  public void setup()
	  {
		  driver=new ChromeDriver();
		  driver.get("https://www.amazon.in/s?k=iphone+17pro+max&crid=133TCRUGEI9M5&sprefix=ipgone%2Caps%2C258&ref=nb_sb_ss_mvt-t11-ranker_5_6");		 
		  driver.manage().window().maximize();
	  }
	 @Test
	 public void test() throws InterruptedException
	 {
	    JavascriptExecutor jc=(JavascriptExecutor)driver;
		jc.executeScript("window.scrollBy(0,100)","");
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2/span")).click();
        String pwin=driver.getWindowHandle();
        Thread.sleep(1000);
        Set<String> allw=driver.getWindowHandles();
        for(String h:allw)
        {
        	if(!h.equalsIgnoreCase(pwin))
        	{
        		driver.switchTo().window(h);
        		jc.executeScript("window.scrollBy(0,500)","");
        		Thread.sleep(1000);
        		WebElement b=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[10]/div[9]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[39]/div[1]/span/span/span/input"));
        		Thread.sleep(2000);
          		b.click();
        	 	driver.close();
        	}
        	Thread.sleep(1000);
        	driver.switchTo().window(pwin);
        	Thread.sleep(2000);
        	WebElement cart=driver.findElement(By.xpath("//*[@id=\"nav-cart-text-container\"]/span[2]"));
        	cart.click();
        }
	 }
	 @AfterTest
	 public void close()
	 {
		 driver.quit();
	 }
}
