package practiceSelenium;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrPractice 
{
  WebDriver driver;
  @Parameters("browsers")
  @BeforeTest
  public void setUP(String browsers)
  {
	  if(browsers.equalsIgnoreCase("chrm"))
	  {
		  driver=new ChromeDriver();
	  }
	  else if(browsers.equalsIgnoreCase("edged"))
	  {
		  driver=new EdgeDriver();
	  }
	  else
	  {
		  driver=new FirefoxDriver();
	  }
  }
  @Parameters
  @Test
  public void fbCross()
  {
	  driver.get("https://www.facebook.com/");
	  driver.manage().window().maximize();
	  driver.findElement(By.name("email")).sendKeys("abcd@gmail.com");
	  driver.findElement(By.name("pass")).sendKeys("123456");
	  driver.findElement(By.name("login")).click();
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
