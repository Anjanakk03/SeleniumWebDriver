package practiceSelenium;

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

public class PracticeAll 
{
  ChromeDriver driver;
  @BeforeTest
  public void settings()
  {
	  driver= new ChromeDriver();
	  driver.get("https://artoftesting.com/samplesiteforselenium");
	  driver.manage().window().maximize();
  }
  @Test 
  public void practiceTest() 
  {
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	  String s= driver.getTitle();
      System.out.println("Title is "+s);
	  WebElement fname=driver.findElement(By.name("firstName"));
	  Actions act=new Actions(driver);
	  act.sendKeys(fname,"anu").perform();
	  driver.findElement(By.id("idOfButton")).click();
	  WebElement ale=driver.findElement(By.id("dblClkBtn"));
	  act.doubleClick(ale).perform();
	  driver.switchTo().alert().accept();
	  WebElement rad=driver.findElement(By.xpath("//*[contains(@value,'female')]"));
      rad.isSelected();
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"commonWebElements\"]/form[2]/input[1]"))).click();
      WebElement drop=driver.findElement(By.xpath("//*[@id=\"performance\"]"));
      act.click(drop);
      WebElement b= driver.findElement(By.xpath("/html/body/div[2]/div/div/main/article/div/div/div[2]/button"));
      act.click(b).perform();
      driver.switchTo().alert().accept();
      WebElement con=driver.findElement(By.xpath("/html/body/div[2]/div/div/main/article/div/div/div[3]/button"));
      act.click(con).perform();
      WebElement drg=driver.findElement(By.xpath("/html/body/div[2]/div/div/main/article/div/div/div[4]"));
      act.moveToElement(drg).perform();
  }
  @AfterTest
  public void closing()
  {
	  driver.close();
  }
}
