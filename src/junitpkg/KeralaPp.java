package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPp 
{
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void Loginkerala() 
	{   driver.findElement(By.id("ulogin")).sendKeys("anju");
		driver.findElement(By.id("upass")).sendKeys("12345");
		driver.findElement(By.id("sub_logbtn")).click();
	}
}
