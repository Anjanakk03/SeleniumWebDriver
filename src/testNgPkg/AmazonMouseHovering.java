package testNgPkg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonMouseHovering 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=10017692207044633559&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9149414&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
      driver.manage().window().maximize();
  }
  @Test
  public void mouseOver()
  {
	  WebElement ac=driver.findElement(By.xpath("/html/body/div[1]/header/div/div[1]/div[3]/div/div[2]/a/span"));
      Actions act=new Actions(driver);
      act.moveToElement(ac).perform();
      WebElement li=driver.findElement(By.xpath("/html/body[1]/div[1]/header/div/div[3]/div[2]/div[2]/div/div[3]/ul/li/a"));
      act.contextClick(li).perform();
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}

