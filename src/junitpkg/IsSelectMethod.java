package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectMethod
{
  ChromeDriver driver;
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
  }
  @Test
  public void select()
  {
	 WebElement s= driver.findElement(By.xpath("//*[contains(@value,'m')]")); ////form[contains(@name,'register_mail')]/div/div[9]/div/label[1]/input
	  if(s.isSelected())
	  {
		  System.out.println("gender is selected");
	  }
	  else
	  {
		  System.out.println("gender not selected");
	  }
  }
}
