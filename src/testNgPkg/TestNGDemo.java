package testNgPkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo 
{
	@BeforeTest
	public void setup()
	{
	System.out.println("Browser opening");
	}
	@BeforeMethod
	public void urlLoad()
	{
	System.out.println("Open URL");	
	}
	@Test(priority=1,dependsOnMethods="test2")     //here test 1 depends on test 2
	public void test1()             //for each test @before test is loading first --> @test -->@afterMethod
	{
	 System.out.println("Test 1");	
	}
	@Test(priority=3,enabled=true)               //enable =false then test cannot run
	
	public void test2()                     //lesser value is higher priority
	{
	System.out.println("Test 2");
	}
	@Test(priority=0,invocationCount=2)     //incocationCount is used to run same test multiple times
	public void test3()
	{
	System.out.println("Test 3");
	}
	@Test(priority=4,enabled=false)
	public void test4()
	{
		System.out.println("test 4");
	}
	@AfterTest
	public void report()
	{
	System.out.println("XML report");	
	}
	@AfterMethod
	public void close()
	{
		System.out.println("Closing");
	}
}
