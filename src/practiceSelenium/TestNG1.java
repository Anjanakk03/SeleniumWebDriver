package practiceSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNG1 
{
	
 ChromeDriver driver;
 @BeforeTest
 public void setups()
 {
	 driver= new ChromeDriver();
 }
 @BeforeMethod
 public void loadUrl()
 {
	 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	 driver.manage().window().maximize();
 }
 @Test()
 public void testLg()
 {
	 String s=driver.getCurrentUrl();
	 System.out.println(s);
 }
 @Test
 public void login()
 {
	 String s1=driver.getCurrentUrl();
	 System.out.println(s1);
	 driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("anu");
	 driver.findElement(By.xpath("//input[contains(@name,'login')]")).sendKeys("anu12Anu");
 }
 @AfterTest
 public void report()
 {
	 driver.close();
	 System.out.println("Report generated");
 }
 @AfterMethod
 public void teardown()
 {
	 System.out.println("closed");
 }
}
 

