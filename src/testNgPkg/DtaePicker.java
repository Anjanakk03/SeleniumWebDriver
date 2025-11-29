package testNgPkg;

import java.time.Duration;
import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DtaePicker 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver= new ChromeDriver();
	  driver.get("https://demo.automationtesting.in/Datepicker.html");
	  driver.manage().window().maximize();
  }
  @Test
  public void datepickerTest() throws InterruptedException
  {
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  driver.findElement(By.id("datepicker1")).click();
	  datePickerMethod("December 2025","26");
  }
  public void datePickerMethod(String expmonth,String expdate) throws InterruptedException
  {
	  while(true)
	  {
		  String month=driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/div")).getText();
		  System.out.println(month);
		  if(month.equals(expmonth))
		  {
			  break;
		  }
		  else
		  {
			  driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
		  }
	  }
	  ArrayList<WebElement> dates=(ArrayList<WebElement>) driver.findElements(By.xpath("//*[@id='ui-datepicker-div']/table/tbody/tr/td/a"));
	  
	  for(WebElement d:dates)
	  {
		  String DateText=d.getText();
		  if(DateText.equals(expdate))
		  {
			  d.click();
			  break;
		  }
	  }  
	  Thread.sleep(1000);
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
