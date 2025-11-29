package junitpkg;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextReddiff 
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
  }
  @Test
  public void gettext()
  {
	  WebElement btn=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
	  String s= btn.getAttribute("value");
	  System.out.println(s);
  }
  @After
  public void close()
  {
	   driver.close();
  }
}
