package practiceSelenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class PhilzCoffee 
{
  WebDriver driver;
  @BeforeTest 
  public void setups()
  {
	  driver=new ChromeDriver();
	  driver.get("https://philzcoffee.com/");
	  driver.manage().window().maximize();
  }
  @Test(priority=1,enabled=true)
  public void philzCafe()
  {
	  System.out.println(driver.getTitle());
	  WebElement logo=driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/figure/a/img"));
	  Actions act=new Actions(driver);
	  act.doubleClick(logo).perform();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	  WebElement shop=driver.findElement(By.xpath("//*[@id=\"main-nav-bar\"]/div/ul/li[1]/a"));
	  act.click(shop).perform();
	  WebElement cofee=driver.findElement(By.linkText("Coffee"));
	  act.click(cofee).perform();
	  String url=driver.getCurrentUrl();
      System.out.println("Current URL is : "+ url);
      driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/div/div[7]")).click();
      driver.findElement(By.xpath("//*[@id=\"add-to-cart-form-55-Flavored\"]/div[3]/button")).click();
      driver.findElement(By.xpath("//*[@id=\"slide-close\"]")).click();
      driver.navigate().back();
      JavascriptExecutor jc=(JavascriptExecutor)driver;
	  jc.executeScript("window.scrollBy(0,1000)");
	  driver.findElement(By.xpath("/html/body/div[4]/main/div[7]/div/div/div[2]/form/div/div[1]/div/input")).sendKeys("abcd@gmail.com");
	  driver.findElement(By.xpath("/html/body/div[4]/main/div[7]/div/div/div[2]/form/div/div[2]/input")).click();
  }
  @Test(priority=2,enabled=true)
  public void account() throws Exception
  {
	  Actions act=new Actions(driver);
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
      WebElement acc=driver.findElement(By.xpath("//*[@id=\"nav-bar\"]/li[2]/div/div[1]/div/div[2]"));
      act.moveToElement(acc).perform();
      driver.findElement(By.xpath("//*[@id=\"link-to-account\"]/a[2]")).click();
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"email\"]"))).sendKeys("anju213@gmail.com");
      driver.findElement(By.xpath("//*[@id=\"logon-sequence\"]/div/form/input[2]")).click();
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"spree_user_full_name\"]"))).sendKeys("Aghil");
      WebElement pass=driver.findElement(By.xpath("//*[@id=\"spree_user_password\"]"));
      pass.sendKeys("An234567");
      WebElement rpass=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("spree_user_password_confirmation")));
      act.moveToElement(rpass);
      act.click(pass).keyDown(pass,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
      act.keyDown(pass,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
      act.keyDown(rpass,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[4]/main/div/div/div/turbo-frame/form/div[2]/input"))).click();   
      driver.findElement(By.xpath("//*[@id=\"new_spree_user\"]/div[2]/input")).click();    
      String url1=driver.getCurrentUrl();
      System.out.println("Current URL is : "+ url1);
  }
  @Test(priority=3,enabled=true)
  public void logTest()
  {
	 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	 Actions act=new Actions(driver);
     WebElement ac= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[2]/header/div/div/div/div[3]/ul/li[2]/div/div[1]/div/div[2]")));
     act.moveToElement(ac).perform();
     driver.findElement(By.xpath("/html/body/div[2]/header/div/div/div/div[3]/ul/li[2]/div/div[2]/a[1]")).click();
     wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys("abcd@gmail.com");
     driver.findElement(By.xpath("/html/body/div[4]/main/div/div/div/div[3]/div/div/form/input[2]")).click();
     wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("spree_user[password]"))).sendKeys("Ab123456");
     wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"new_spree_user\"]/input[2]"))).click();
     String url2=driver.getCurrentUrl();
     System.out.println("Current URL is : "+ url2);
  }
  @Test(priority=4)
  public void newLetter() throws IOException
  {
	  File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(s,new File("C:\\Users\\User\\OneDrive\\Desktop\\philz_img.png"));
	  WebElement order=driver.findElement(By.xpath("/html/body/div[2]/header/div/div/div/div[2]/div/div/a"));
	  File ss=order.getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(ss,new File("./Screenshot/orderz.png"));
	  String act=driver.getTitle();
	  System.out.println(act);
	  String exp="My Account - Philz Coffee";
	  Assert.assertEquals(exp, act);
	  System.out.println("Text is Verified");
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}

