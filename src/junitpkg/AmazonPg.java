package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonPg 
{
  ChromeDriver driver;
  @Before
  public void amazonSetup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.amazon.in/s?k=books&crid=6I85TRASTPAB&sprefix=books%2Caps%2C260&ref=nb_sb_noss_2");
      driver.manage().window().maximize();

  }
  @Test
  public void amazonLocator()
  {
   
    driver.findElement(By.id("a-autoid-11-announce")).click();
  }
  @After
  public void close()
  {
	  driver.close();
  }
  
}
