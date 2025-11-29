package practiceSelenium;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DifferentTabs 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver=new ChromeDriver();
	 driver.get("https://www.egrantz.kerala.gov.in/");
	 driver.manage().window().maximize();
 }
 @Test
 public void test()
 {
	 driver.switchTo().newWindow(WindowType.TAB);
	 driver.get("https://www.facebook.com/");
	 System.out.println(driver.getTitle());
	 driver.switchTo().newWindow(WindowType.TAB);
	 driver.get("https://timesmed.com/");
	 System.out.println(driver.getTitle());
	 ArrayList<String> l=new ArrayList<> (driver.getWindowHandles());
	 driver.switchTo().window(l.get(1));
 }
@AfterTest
public void close()
{
 driver.quit();	
}
}
