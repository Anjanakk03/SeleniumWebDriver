package testNgPkg;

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

public class FileUploadTask 
{
  ChromeDriver driver;
  @BeforeTest
  public void Setup()
  {
	  driver= new ChromeDriver();
	  driver.get("https://demo.guru99.com/test/upload/");
      driver.manage().window().maximize();
  } 
  @Test
  public void taskroboCls() throws AWTException, InterruptedException
  {
	  driver.findElement(By.xpath("/html/body")).click();
	  fileupld("C:\\Users\\User\\OneDrive\\Documents\\srs.docx");
	  Thread.sleep(2000);
      driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/center/span/input")).click();
	  driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/div[1]/button")).click();
  }
  private void fileupld(String fpath) throws AWTException 
  {
    StringSelection str=new StringSelection(fpath);
    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
    Robot robo=new Robot();
    robo.keyPress(KeyEvent.VK_CONTROL);
    robo.keyPress(KeyEvent.VK_V);
    robo.keyRelease(KeyEvent.VK_V);
    robo.keyRelease(KeyEvent.VK_CONTROL);
    robo.delay(2000);
    robo.keyPress(KeyEvent.VK_ENTER);
    robo.keyRelease(KeyEvent.VK_ENTER);
    robo.delay(2000);
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
