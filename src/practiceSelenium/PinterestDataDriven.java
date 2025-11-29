package practiceSelenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PinterestDataDriven
{
   WebDriver driver;
   @BeforeTest
   public void setup()
   {
	   driver= new ChromeDriver();
	   driver.get("https://in.pinterest.com/");
	   driver.manage().window().maximize();
   }
   @Test
   public void testing() throws IOException, InterruptedException
   {
	   driver.findElement(By.xpath("//*[@id=\"__PWS_ROOT__\"]/div[1]/header/div[1]/nav/div[2]/div[2]/button")).click();
	   FileInputStream fp=new FileInputStream("C:\\Users\\User\\OneDrive\\Documents\\Book3.xlsx");
	   XSSFWorkbook b=new XSSFWorkbook(fp);
	   XSSFSheet s=b.getSheet("Sheet1");
	   int rc=s.getLastRowNum();
       for(int i=1;i<=rc;i++)
       {
    	   String u=s.getRow(i).getCell(0).getStringCellValue();
    	   String p=s.getRow(i).getCell(1).getStringCellValue();
    	   driver.findElement(By.xpath("//*[@id=\"email\"]")).clear();
    	   Thread.sleep(2000);
    	   driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys(u);
    	   driver.findElement(By.xpath("//*[@id=\"password\"]")).clear();
    	   Thread.sleep(2000);
    	   driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(p);
    	   driver.findElement(By.xpath("//*[@id=\"__PWS_ROOT__\"]/div[1]/div[2]/div/div/div/div/div/div[4]/div[1]/form/div[7]/button")).click();
       }
   }
   @AfterTest
   public void close()
   {
	   driver.close();
   }
}
