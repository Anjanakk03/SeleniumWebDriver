package practiceSelenium;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginREDIFF 
{
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}
	@Test
	public void loginRedif()
	{
		driver.findElement(By.id("login1")).sendKeys("anju123");
		driver.findElement(By.id("password")).sendKeys("12344");
	    driver.findElement(By.name("proceed")).click();
	}
}
