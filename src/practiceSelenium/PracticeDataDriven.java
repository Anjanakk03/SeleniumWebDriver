package practiceSelenium;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PracticeDataDriven 
{
	ChromeDriver driver;
    @BeforeTest
    public void set()
    {
    	driver=new ChromeDriver();
    }
	@Test
	public void TestPractice() throws IOException
	{
		driver.get("https://www.instagram.com/");
		driver.manage().window().maximize();
		FileInputStream fp=new FileInputStream("C:\\Users\\User\\OneDrive\\Desktop\\instaPs.xlsx");
		XSSFWorkbook wbook=new XSSFWorkbook(fp);
		XSSFSheet sh=wbook.getSheet("Sheet1");
		int rc=sh.getLastRowNum();
		System.out.println(rc);
		for(int i=1;i<=rc;i++)
		{
			String user=sh.getRow(i).getCell(0).getStringCellValue();
			String pass=sh.getRow(i).getCell(1).getStringCellValue();
			driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[1]/div/label/input")).clear();
		    driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[1]/div/label/input")).sendKeys(user);
		    driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[2]/div/label/input")).clear();
		    driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[2]/div/label/input")).sendKeys(pass);
		    driver.findElement(By.xpath("//*[@id=\"loginForm\"]/div[1]/div[3]")).click();  	      
		}
	}
	@AfterTest
	public void close()
	{
		driver.close();
	}
}
