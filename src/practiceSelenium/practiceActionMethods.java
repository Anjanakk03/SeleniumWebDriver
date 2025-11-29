package practiceSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class practiceActionMethods 
{
   ChromeDriver driver=new ChromeDriver();
   @BeforeTest
   public void setup()
   {
	   driver=new ChromeDriver();
	   driver.get("https://timesmed.com/");
	   driver.manage().window().maximize();
   }
   @Test
   public void timeTest() throws Exception
   {

	   WebElement lg=driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div[1]/a/img"));
       Actions act=new Actions(driver);
	   act.click(lg).perform();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	   WebElement acc=driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div[4]/div[2]/div/a/span"));
	   act.moveToElement(acc).perform();
	   WebElement reg=driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div[4]/div[2]/div/div/a[1]"));
	   act.click(reg).perform();
	   WebElement use=driver.findElement(By.xpath("/html/body/div[6]/section/section/div/div/div/div[2]/div/a/div/div/div/i"));
	   act.click(use).perform();
	   WebElement name=driver.findElement(By.xpath("//input[contains(@name,'User_Name')]"));
	   act.sendKeys(name, "anju").perform();
	   WebElement mail=driver.findElement(By.xpath("//input[contains(@name,'Emailid')]"));
	   act.sendKeys(mail,"anju123@gmail.com").perform();
	   Thread.sleep(3000);
       
	   WebElement phone=driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div/div[2]/form/div[3]/div/input"));
       phone.sendKeys("4684674660");
	   act.sendKeys(phone, "2356587945").perform();
	   WebElement age=driver.findElement(By.xpath("//input[contains(@name,'Age')]"));
	   act.sendKeys(age,"26").perform();
	   
	   WebElement gen=driver.findElement(By.xpath("//input[contains(@value,'Female')]"));
	   act.click(gen).perform();
	   WebElement passwd=driver.findElement(By.xpath("//input[contains(@name,'Password')]"));
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	   act.sendKeys(passwd, "123455").perform();

	   WebElement ref=driver.findElement(By.xpath("//input[contains(@name,'referral_code')]"));
	   act.sendKeys(ref, "yy").perform();
	   WebElement bt=driver.findElement(By.xpath("//input[contains(@name,'Doc')]"));
	   act.click(bt).perform();
	   driver.navigate().back();
	   Thread.sleep(3000);
	   driver.navigate().back();
	   WebElement srch=driver.findElement(By.xpath("//*[contains(@id,'search_text')]"));
	   act.doubleClick(srch).perform();
	   WebElement opt=driver.findElement(By.xpath("/html/body/div[5]/div/div[2]/div/div[1]/div/div[3]/div[2]/div[1]/ul[1]/li[3]/a/span"));
	   act.moveToElement(opt).click().perform();
	   driver.navigate().back();
	   Thread.sleep(3000);
	   act.perform();
	   
   }
   @AfterTest
   public void close()
   {
	   driver.close();
   }
}

//WebElement code=driver.findElement(By.xpath("//*[contains(@name,'Country_id')]"));
//Select ob=new Select(code);
//ob.selectByValue("1");
