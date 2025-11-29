package webdriverpg;
import org.openqa.selenium.chrome.ChromeDriver;
public class ChromeAccessPg 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();//to open a browser
		driver.get("https://www.google.com/");//to launch the web application or url
		driver.manage().window().maximize();//maximize the window
		driver.close();//To close current tab
		driver.quit(); // To close entire window
	}
}
