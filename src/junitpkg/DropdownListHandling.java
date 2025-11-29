package junitpkg;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class DropdownListHandling 
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  driver.manage().window().maximize();
  }
  @Test
  public void dropDownHandle()
  {
	  WebElement day=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
	  Select days=new Select(day);
	  days.selectByValue("10");
	  WebElement month=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
	  Select months=new Select(month);
	  months.selectByValue("05");
	  WebElement year=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
	  Select years=new Select(year);
	  years.selectByValue("2003");
	  WebElement live=driver.findElement(By.xpath("//*[contains(@name,'country')]"));
	  Select livein=new Select(live);
	  livein.selectByVisibleText("India");
	  WebElement city=driver.findElement(By.xpath("//*[contains(@name,'city')]"));
	  Select cities=new Select(city);
	  cities.selectByValue("Agra");
  }
  @After
  public void close()
  {
	  driver.close();
  }
  
}
