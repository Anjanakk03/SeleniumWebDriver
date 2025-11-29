package testNgPkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropPg
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://demo.guru99.com/test/drag_drop.html");
	  driver.manage().window().maximize();
  }
  @Test
  public void testDragDrop()
  {  
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  Actions act=new Actions(driver);
	  WebElement bank=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[5]/a"));
	  WebElement des1=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[1]/table/tbody/tr/td[1]/div/div/ol/li"));
	  act.dragAndDrop(bank, des1).perform();	 
	  WebElement cash=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[2]/a"));
	  WebElement des2=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[1]/table/tbody/tr/td[2]/div/div/ol/li"));
	  act.dragAndDrop(cash, des2).perform();
	  WebElement sale=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[6]/a"));
	  WebElement des3=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[2]/table/tbody/tr/td[1]/div/div/ol/li"));
	  act.dragAndDrop(sale, des3).perform();
      WebElement amt=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[1]/div/ul/li[4]/a"));
      WebElement des4=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/table/tbody/tr/td[2]/table/tbody/tr/td[2]/div/div/ol/li"));
      act.dragAndDrop(amt, des4).perform();
      WebElement p=driver.findElement(By.xpath("/html/body/section/div/div/main/div/div/div/div/div/div/div[5]/a"));
      act.click(p);
      System.out.println(p.getText());
      
  }    
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}

