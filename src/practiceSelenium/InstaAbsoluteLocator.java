package practiceSelenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class InstaAbsoluteLocator 
{
ChromeDriver driver;
@Before
public void setup()
{
	driver= new ChromeDriver();
	driver.get("https://www.instagram.com/");
	driver.manage().window().maximize();
}
@Test
public void loginInsta()
{
	driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[1]/div/label/input")).sendKeys("_anju_");
	driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[2]/div/label/input")).sendKeys("1234");
	driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div/div/div[1]/div[1]/div/section/main/article/div[2]/div[1]/div[2]/div/form/div[1]/div[3]")).click();
}
@After
public void close()
{
driver.close();	
}
}
