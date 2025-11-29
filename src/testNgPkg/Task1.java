package testNgPkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task1
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	  driver.manage().window().maximize();
  }
  @Test
  public void test()
  {
	  WebElement rigt=driver.findElement(By.xpath("/html/body/span"));
	  WebElement edit=driver.findElement(By.xpath("/html/body/ul/li[1]"));
	  WebElement btn=driver.findElement(By.xpath("/html/body/button"));
	  Actions act=new Actions(driver);
	  act.contextClick(rigt).perform();
	   edit.click();
	  driver.switchTo().alert().accept();
	  act.doubleClick(btn).perform();
	  Alert a=driver.switchTo().alert();
	  String s= a.getText();
	  System.out.println(s);  
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
