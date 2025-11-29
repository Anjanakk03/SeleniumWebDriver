package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathFb 
{
   ChromeDriver driver;
   @Before 
   public void setup()
    {
	   
	   driver=new ChromeDriver();
	   driver.get("https://www.facebook.com/");
	   driver.manage().window().maximize();
    }
   @Test
   public void locatorRelative()
   {
	   driver.findElement(By.xpath("//input[@name='email']")).sendKeys("anju@gmail.com");   
	   driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("12344");
	   driver.findElement(By.xpath("//button[@name='login']")).click();
   }

}
