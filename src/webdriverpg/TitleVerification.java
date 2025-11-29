package webdriverpg;
import org.openqa.selenium.chrome.ChromeDriver;
public class TitleVerification 
{
	public static void main(String[] args) 
	
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String expTitle="Google";
		String actualTitle=driver.getTitle();//to get the title of the page
		System.out.println(actualTitle);
		driver.close();
		if(expTitle.equals(actualTitle))
		{
			System.out.println("Test Pass");
		}
		else
		{
			System.out.println("Test Failed");
		}
	}

}
