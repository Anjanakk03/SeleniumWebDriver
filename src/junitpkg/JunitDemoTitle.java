package junitpkg;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemoTitle 
{
  ChromeDriver driver;
  @Before  // activities done before testing
   public void setUp()
   {
	 driver=new ChromeDriver();
	 driver.get("https://www.google.com/");
	 driver.manage().window().maximize();
   }
  @Test  // activities done in testing step
   public void titleVerification()
    {
     String exp="Google";
     String Actual=driver.getTitle();
     if(exp.equalsIgnoreCase(Actual))
      {
        System.out.println("Passed");	
      }
     else
      {
       System.out.println("Failed");
      }
    }
   @After  //activities done after testing
     public void tearDown()
      {
       driver.close();	
      }
 }
