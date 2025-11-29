package practiceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Pinterestsgnup 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup() 
 {  
	 driver=new ChromeDriver();
	 driver.get("https://in.pinterest.com/");
	 driver.manage().window().maximize();
 }
 @Test
 public void SignupTest() throws InterruptedException
 {
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 driver.findElement(By.xpath("//*[@id=\"__PWS_ROOT__\"]/div[1]/header/div[1]/nav/div[2]/div[3]/button")).click();
	 driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div/div/div/div/div[1]/div[5]/div/div[1]/form/div[2]/div/div[2]/div/input")).sendKeys("abcd@gmail.com");
	 driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div/div/div/div/div[1]/div[5]/div/div[1]/form/div[4]/div[2]/div/input")).sendKeys("123456Ab");
	 driver.findElement(By.id("birthdate")).sendKeys("10-12-2000");
	 driver.findElement(By.xpath("//*[@id=\"__PWS_ROOT__\"]/div[1]/div[2]/div/div/div/div/div[1]/div[5]/div/div[1]/form/div[9]/button")).click();
     Thread.sleep(2000);
 }
 @AfterTest
 public void close()
 {
	 driver.close();
 }
}
