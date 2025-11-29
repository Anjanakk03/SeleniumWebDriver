package testNgPkg;

import java.util.ArrayList;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TabHandling 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver= new ChromeDriver();
	 driver.get("https://demo.guru99.com/popup.php");
     driver.manage().window().maximize();
 }
 @Test
 public void tets()
 {
	 driver.switchTo().newWindow(WindowType.TAB);
	 driver.get("https://www.google.com/");
	 driver.switchTo().newWindow(WindowType.TAB);
	 driver.get("https://www.ebay.com/");
	 System.out.println(driver.getTitle());
	 ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
	 driver.switchTo().window(li.get(1));
 }
 @AfterTest
 public void close()
 {
	 driver.quit();
 }
}
