package testNgPkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
public class ScreenshotPg 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver= new  ChromeDriver();
	  driver.get("https://www.facebook.com/");
     driver.manage().window().maximize();
  }
  //Page screenshot
  @Test              
  public void screensht() throws IOException
  {
	  File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(c, new File("C:\\Users\\User\\OneDrive\\Desktop\\screenshotsspg.png"));
  }
//WebElement screenshot
  @Test                 
  public void elementSs() throws IOException
  {
	  WebElement btn=driver.findElement(By.name("login"));
	  File s=btn.getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(s, new File("./Screenshot/btnImg.png"));
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
