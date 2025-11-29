package practiceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScrollDownHandling 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.rediff.com/");
	  driver.manage().window().maximize();
  }
 
  @Test
  public void testscroll()
  
  { 
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
      WebElement btn =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div/div[3]/a[1]")));
      btn.click();
      JavascriptExecutor js=(JavascriptExecutor)driver;
  	  js.executeScript("window.scrollBy(0,3500)", "");
	  String s= driver.getCurrentUrl();
	  System.out.println("Current URL is : "+s);
	  
	  
  }
}
