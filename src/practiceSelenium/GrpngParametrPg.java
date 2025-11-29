package practiceSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class GrpngParametrPg 
{
ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver=new ChromeDriver();
	 driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
 }
 @Parameters({"user", "pass"})
 @Test()
 public void rdTest(String user,String pass)
 {
 driver.findElement(By.id("login1")).sendKeys(user);
 driver.findElement(By.id("password")).sendKeys(pass);
 driver.findElement(By.name("proceed")).click();
 
}
}
