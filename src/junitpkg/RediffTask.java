package junitpkg;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffTask 
{
 ChromeDriver driver;
 @Before 
 public void setup()
 {
	 driver=new ChromeDriver();
	 driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
     driver.manage().window().maximize();
 } 
 @Test
 public void Task()
 {
	 List <WebElement> li=driver.findElements(By.tagName("a"));
	 int c=li.size();
	 System.out.println(c);
	 if(c==30)
	 {
		 System.out.println("Total number of links is 30");
	 }
	 else
	 {
		 System.out.println("Number of links not equal to 30");
	 }
	 String exp="Create a Rediffmail account";
	 String act=driver.getPageSource();
	 if(act.contains(exp))
	 {
		 System.out.println("Text is present");
	 }
	 else
	 {
		 System.out.println("Not present");
	 }
 }
}
