package testNgPkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandling 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://demo.guru99.com/popup.php");
	  driver.manage().window().maximize();
  }
  @Test
  public void WindowTest() throws InterruptedException
  {
	 String parentWindow=driver.getWindowHandle();
	 System.out.println("Title :"+ driver.getTitle());
	 driver.findElement(By.xpath("/html/body/p[1]/a")).click();
	 Set<String> allWindow=driver.getWindowHandles();
	 
	 for(String handle:allWindow)
	 {
		 if(!handle.equalsIgnoreCase(parentWindow))
		 {
			 driver.switchTo().window(handle);
			 driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abcd@gmail.com");
			 Thread.sleep(2000);
			 System.out.println(" Current Title"+driver.getTitle());
			 driver.close();
		 }
		 driver.switchTo().window(parentWindow);
	 }
}
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
