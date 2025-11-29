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

public class FileUploadRobotClsPg
{
  ChromeDriver driver;
  @BeforeTest
  public void setu()
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.ilovepdf.com/word_to_pdf");
	  driver.manage().window().maximize();
  }
  @Test
  public void roboCls() throws InterruptedException, AWTException
  {
	  driver.findElement(By.xpath("//*[@id=\"pickfiles\"]/span")).click();
	  fileUpload("C:\\Users\\User\\OneDrive\\Documents\\srs.docx");  
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("/html/body/div[1]/div[1]/button/span[1]")).click();
  }
  private void fileUpload(String filepath) throws AWTException 
  {
	StringSelection str=new StringSelection(filepath);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
	Robot ob=new Robot();
	ob.keyPress(KeyEvent.VK_CONTROL);
	ob.keyPress(KeyEvent.VK_V);
	ob.keyRelease(KeyEvent.VK_V);
	ob.keyRelease(KeyEvent.VK_CONTROL);
    ob.delay(2000);
    ob.keyPress(KeyEvent.VK_ENTER);
    ob.keyRelease(KeyEvent.VK_ENTER);
    ob.delay(2000);
	
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
