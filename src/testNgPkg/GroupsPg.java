package testNgPkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GroupsPg 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup() 
 {
	 driver=new ChromeDriver();
	 System.out.println("Browser opens");
 }

	@BeforeMethod
	public void urlLoad()
	{
	System.out.println("Open URL");	
	}
	@Test(priority=1,groups="sanity")     
	public void test1()             
	{
	 System.out.println("Test 1");	
	}
	@Test(priority=3,enabled=true)              
	
	public void test2()                     
	{
	System.out.println("Test 2");
	}
	@Test(priority=0,invocationCount=2)     
	public void test3()
	{
	System.out.println("Test 3");
	}
	@Test(priority=2,groups="smoke")
	public void test4s()
	{
		System.out.println("Test 4");
	}
}
