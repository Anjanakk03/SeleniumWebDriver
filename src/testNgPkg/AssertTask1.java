package testNgPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AssertTask1 
{
ChromeDriver driver;
@BeforeTest
  public void setup()
{
   	driver=new ChromeDriver();
   	driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
}
@Test
public void testsBtn()
{
  WebElement btn=driver.findElement(By.xpath("//input[contains(@name,'btnchkavail')]"));	
  String exp="Check availability";
  String act=btn.getAttribute("value");
  System.out.println(act);
  Assert.assertEquals(exp, act);
  System.out.println("Hello");
}
}
