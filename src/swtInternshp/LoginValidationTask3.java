package swtInternshp;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginValidationTask3 
{
  ChromeDriver driver;
  @BeforeTest
  public void setup()
  {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	
  }
  @Test
  public void loginSwag() throws IOException, InterruptedException
  {
	FileInputStream fp=new FileInputStream("C:\\Users\\User\\OneDrive\\Documents\\swaglab.xlsx");  
	XSSFWorkbook wbook=new XSSFWorkbook(fp);
	XSSFSheet sh=wbook.getSheet("Sheet1");
	int Rcount=sh.getLastRowNum();
	System.out.println(Rcount);
	for(int i=1;i<=Rcount;i++)
	{
		 String username=sh.getRow(i).getCell(0).getStringCellValue();
		 String password= sh.getRow(i).getCell(1).getStringCellValue();
		 driver.findElement(By.id("user-name")).clear();
		 driver.findElement(By.id("user-name")).sendKeys(username);
		 driver.findElement(By.id("password")).clear();
		 driver.findElement(By.id("password")).sendKeys(password);
		 driver.findElement(By.name("login-button")).click();	
	}
  }
  @AfterTest
  public void close()
  {
	  driver.close();
  }
}
