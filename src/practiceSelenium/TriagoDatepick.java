package practiceSelenium;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class TriagoDatepick {


	ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver =new ChromeDriver();
	 driver.get("https://www.trivago.in/");
     driver.manage().window().maximize();
 }

	
	@org.testng.annotations.Test
	public void Test()
	{
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	    // Open calendar
	    driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/fieldset/button/span/span[2]/span[2]")).click();

	    // Check-in
	    selectDate("December 2025", "25");

	    // Check-out
	    selectDate("December 2025", "28");
	}

	
	public void selectDate(String expMonthYear, String expDay)
	{
	    // STEP 1 → Move until correct month appears in either left or right calendar
	    while (true)
	    {
	        ArrayList<WebElement> months = (ArrayList<WebElement>) driver.findElements(
	                By.xpath("//h3[contains(@class,'CalendarMonth')]"));

	        boolean monthFound = false;

	        for (WebElement m : months)
	        {
	            if (m.getText().equals(expMonthYear))
	            {
	                monthFound = true;
	                break;
	            }
	        }

	        if (monthFound)
	            break;   // desired month found in one of the two calendars

	        // click next
	        driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/button[2]")).click();
	        
	    }

	    // STEP 2 → Get all dates from BOTH VISIBLE MONTHS
	    ArrayList<WebElement> allDates = (ArrayList<WebElement>) driver.findElements(By.xpath("//*[@id=\"overlay-root\"]/div/section/main/div/div/div/div[2]/div[1]/div/button[24]/time"));

	    // STEP 3 → Select date
	    for (WebElement date : allDates)
	    {
	        if (date.getText().equals(expDay))
	        {
	            date.click();
	            break;
	        }
	    }
	}

}
