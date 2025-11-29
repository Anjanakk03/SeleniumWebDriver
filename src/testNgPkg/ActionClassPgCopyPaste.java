package testNgPkg;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionClassPgCopyPaste 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	  driver.manage().window().maximize();
  }
  @Test
  public void copypaste()
  {
	  WebElement fullname=driver.findElement(By.xpath("//*[contains(@name,'name')]"));
	  fullname.sendKeys("Anjana");
	  WebElement chooseId=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
	  WebElement pass=driver.findElement(By.xpath("//*[contains(@name,'passwd')]"));
	  pass.sendKeys("123456@Ab");
	  WebElement repass=driver.findElement(By.xpath("//*[contains(@name,'confirm_passwd')]"));	
	  Actions act=new Actions(driver);
	  act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);  // click ctrl+A
	  act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);  // click ctrl+c
	  act.keyDown(chooseId,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);  ////click ctrl+v
	  act.keyDown(pass,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
	  act.keyDown(pass,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	  act.keyDown(repass,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
	  
	  act.perform();
  }
}
