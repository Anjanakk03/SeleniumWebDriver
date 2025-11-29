package practiceSelenium;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpldChatGpt 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://chatgpt.com/");
	  driver.manage().window().maximize();
  }
  @Test
  public void testChatgpt() throws AWTException, InterruptedException
  {  
	  driver.findElement(By.xpath("//*[@id=\"radix-_R_5jmkt95caikq678jacm_\"]/button")).click();
      Thread.sleep(2000);
      driver.findElement(By.xpath("//*[@id=\"radix-_R_1ctl7a9b2kl6hhq4qj5H1_\"]/div[3]")).click();
      docUpload("C:\\Users\\User\\OneDrive\\Pictures\\LEAF.png");
      driver.findElement(By.xpath("//*[@id=\"prompt-textarea\"]")).sendKeys("explain");
  }
  private void docUpload(String fpath) throws AWTException
  {
	StringSelection str=new StringSelection(fpath);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
	Robot rb=new Robot();
	rb.keyPress(KeyEvent.VK_CONTROL);
	rb.keyPress(KeyEvent.VK_V);
	rb.keyRelease(KeyEvent.VK_V);
	rb.keyRelease(KeyEvent.VK_CONTROL);
	rb.delay(2000);
	rb.keyPress(KeyEvent.VK_ENTER);
    rb.keyRelease(KeyEvent.VK_ENTER);
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
