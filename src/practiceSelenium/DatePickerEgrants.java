package practiceSelenium;

import java.awt.List;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatePickerEgrants 
{
ChromeDriver driver;
@BeforeTest
public void setup()
{
	driver=new ChromeDriver();
	driver.get("https://egrantz.kerala.gov.in/Registration/search_application_stat");
	driver.manage().window().maximize();
}
@Test
public void testEg() throws InterruptedException
{
  driver.findElement(By.name("adh_no")).sendKeys("399703197357");
  driver.findElement(By.name("txt_dob")).click();
  datepick("NOVEMBER 2015","12");	
  driver.findElement(By.xpath("/html/body/div[4]/div/div[2]/button[4]")).click();
}
public void datepick(String month,String date) throws InterruptedException
{
	  while(true)
	  {
		  Thread.sleep(2000);
	  String m=driver.findElement(By.xpath("//*[@id=\"dtp_qwWNy\"]/div/div[1]/div[3]/div[1]/div")).getText();
	  if(m.equals(month))
	  {
	   break;
	  }
	  else
	  {
	  driver.findElement(By.xpath("/html/body/div[4]/div/div[1]/div[1]/div[3]/div[1]/a/i")).click();	
	  }
	  }
	  String expdt = "12";

	  ArrayList<WebElement> dt = (ArrayList<WebElement>) driver.findElements(By.xpath("//*[@id=\"dtp_qwWNy\"]/div/div[1]/div[3]/div[1]/table/tbody/tr/td/a"));

	  for (WebElement d : dt)
	  {
	      if (d.getText().equals(expdt))
	      {
	          d.click();
	          break;
	      }
	  }
}
@AfterTest
public void close()
{
driver.close();
}
}
