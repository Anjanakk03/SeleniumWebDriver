package testNgPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AssertionsPg 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	  driver= new ChromeDriver();
	  driver.get("https://www.ebay.com/");
	  driver.manage().window().maximize();
  }
  @Test                                              //Hard Assertion
  public void eBayTestTitle()                                   
  {
	  String expTitle="Electronics, Cars, Fashion, Collectibles & More | eBay";
	  String actTitle=driver.getTitle();
	  System.out.println("Actual Title : "+ actTitle);
	  Assert.assertEquals(expTitle, actTitle); 
	  System.out.println("Hello");
  }
  @Test
  public void lgVerify()
  {
	  WebElement logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]"));
	  Boolean b= logo.isDisplayed();
	  Assert.assertTrue(b);
	  System.out.println("Hai");
  }              
  @Test
  public void eBaysTest()                            //Soft Assertion
  {
	  
	  //title Verification
	  String exp="Electronics, Cars, Fashion, Collectibles & More | eBay";
	  String act=driver.getTitle();
	  
	  if(exp.equalsIgnoreCase(act))
	  {
		  System.out.println("Actual Title : "+ act);  
	  }
	  else
	  {
		  System.out.println("Expected Title and Actual Title are different");
	  }
	  System.out.println("Title Verification");
	  // Logo Verification 
	  WebElement lgs=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]"));
	  if( lgs.isDisplayed())
	  {
		  System.out.println("Logo is Present");
	  }	 
	  else
	  {
		  System.out.println("Logo is not present");
	  }
	  System.out.println("Hello");
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
