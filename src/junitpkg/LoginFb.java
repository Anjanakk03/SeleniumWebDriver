package junitpkg;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFb 
{
   ChromeDriver driver;
   @Before
   public void setUp()
   {
	   driver=new ChromeDriver();
	   driver.get("https://www.facebook.com/");
	   driver.manage().window().maximize();   
   }
   
   @Test
   public void loginFacebook()
   {
	   driver.findElement(By.id("email")).sendKeys("anjanakkanju6003@gmail.com");
	   driver.findElement(By.id("pass")).sendKeys("12345");
	   driver.findElement(By.name("login")).click();
   }
   
}
