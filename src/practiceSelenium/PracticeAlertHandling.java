package practiceSelenium;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeAlertHandling 
{
 ChromeDriver driver;
 @Before
 public void setups()
 {
	 driver=new ChromeDriver();
	 driver.get("https://www.gonitro.com/pdf-to-word?srsltid=AfmBOorfnJ9ofOlGRuiLuAbSodaBBYJJQT4o1a-LQEbNdgs7hwTntgFW");
     driver.manage().window().maximize();
 }
 @Test
 public void alertss() throws Exception
 {
	 WebElement pop=driver.findElement(By.xpath("/html/body/div[6]/div[2]/div/div/div[3]/button"));
	 pop.click();
	 Alert a=driver.switchTo().alert();
	 Thread.sleep(3000);
	 System.out.println(a.getText());
	 a.dismiss();
 }
 @After
 public void close()
 {
	 driver.close();
 }
}
