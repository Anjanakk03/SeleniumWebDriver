package practiceSelenium;

import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class PracticeRediff 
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
  public void practice()
  {
	  driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div[2]/div[3]/p/a")).click();
	  driver.findElement(By.xpath("//input[contains(@name,'name')]")).sendKeys("Anuvinda");
	  driver.findElement(By.xpath("//input[contains(@name,'login')]")).sendKeys("Anu123Vinda");
	  driver.findElement(By.xpath("//input[contains(@name,'btnchkavail')]")).click();
	  driver.findElement(By.xpath("//input[contains(@name,'passwd')]")).sendKeys("123456A@");
	  driver.findElement(By.xpath("//input[contains(@name,'confirm_passwd')]")).sendKeys("123456A@");
	  WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
	  Select days=new Select(day);
	  days.selectByValue("10");
	  WebElement mnth=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
	  Select month=new Select(mnth);
	  month.selectByValue("05");
	  WebElement yr=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
	  Select year=new Select(yr);
	  year.selectByValue("2003");
	  driver.findElement(By.xpath("//input[contains(@name,'gender')]")).click();
	  WebElement cntry=driver.findElement(By.xpath("//select[contains(@name,'country')]"));
      Select country=new Select(cntry);
      country.selectByVisibleText("India");
      WebElement cty=driver.findElement(By.xpath("//select[contains(@name,'city')]"));
      Select city=new Select(cty);
      city.selectByValue("Agra");
      driver.findElement(By.xpath("//input[contains(@name,'altemail')]")).sendKeys("anuvinda@gmail.com");
      driver.findElement(By.xpath("//*[contains(@name,'mobno')]")).sendKeys("5678873780");
      List<WebElement> li=driver.findElements(By.tagName("a"));
      int c=li.size();
      System.out.println("Total number of links are " + c);
      String s1= driver.getTitle();
      System.out.println(s1);
      String act=driver.getPageSource();
      String exp="";
      if(act.contains(exp))
      {
    	  System.out.println("Text is present");
      }
      else
      {
    	  System.out.println("Text not present");
      }
      WebElement btn=driver.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
      String s=btn.getAttribute("value");
      System.out.println(s);
  }
  @After 
  public void closing()
  {
	  driver.close();
  }
}
