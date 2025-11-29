package practiceSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SndKeyALternateFB 
{
	ChromeDriver driver;
	 @BeforeTest
	 public void setup()
	 {
		 driver= new ChromeDriver();
		 driver.get("https://www.facebook.com/");
	     driver.manage().window().maximize();
	 }
	 @Test
	 public void test()
	 {
		WebElement ele= driver.findElement(By.id("email"));
	    JavascriptExecutor jc=(JavascriptExecutor)driver;
	    jc.executeScript("arguments[0].value='abcd@gmail.com';", ele);
	 }
	 @AfterTest
	 public void close()
	 {
		 driver.close();
	 }
}

