package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling 
{
   ChromeDriver driver;
   @Before
   public void setup()
   {
	   driver =new ChromeDriver();
       driver.get("file:///D:/Anju%20Dell%20Laptop%20Data%2011-09-25/Desktop/Software%20Testing/alerts.html");
       
   }
   @Test
   public void alertpg() throws Exception
   {
	   WebElement btn=driver.findElement(By.xpath("/html/body/input[1]"));
	   btn.click();
	   Thread.sleep(3000);// see the action for some time
	   Alert a=driver.switchTo().alert(); // Switching from browser window to alert window
	   String alertText=a.getText();   //get the alert message text
	   System.out.println(alertText);
	   a.accept(); //used to click ok in alert message
	   WebElement fname=driver.findElement(By.xpath("/html/body/input[2]"));
	   fname.sendKeys("Anjana");
	   WebElement lname=driver.findElement(By.xpath("/html/body/input[3]"));
	   lname.sendKeys("k k");
	   driver.findElement(By.xpath("/html/body/input[4]")).click();   
   }
}


