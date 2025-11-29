package testNgPkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDrivenTest 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver=new ChromeDriver();
 }
 @Test
 public void datadriven() throws InterruptedException, IOException
 {
	 driver.get("https://www.facebook.com/");
	 FileInputStream file=new FileInputStream("C:\\Users\\User\\OneDrive\\Desktop\\Book1.xlsx");
	 XSSFWorkbook wb=new XSSFWorkbook(file);
	 XSSFSheet sh=wb.getSheet("Sheet1");
	 int rCount=sh.getLastRowNum();
	 System.out.println(rCount);
	 
	 for(int i=1;i<=rCount;i++)
	 {
		 String username=sh.getRow(i).getCell(0).getStringCellValue(); //i th row and 9 th column value
		 String password=sh.getRow(i).getCell(1).getStringCellValue();
		 driver.findElement(By.name("email")).clear();
		 driver.findElement(By.name("email")).sendKeys(username);
		 driver.findElement(By.name("pass")).clear();
		 driver.findElement(By.name("pass")).sendKeys(password);
		 driver.findElement(By.name("login")).click();
		 driver.navigate().back();
	 }
 }
 @AfterTest
 public void close()
 {
	 driver.close();
 }
}
