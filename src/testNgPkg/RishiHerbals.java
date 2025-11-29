package testNgPkg;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class RishiHerbals 
{
 ChromeDriver driver;
 @BeforeTest
 public void setup()
 {
	 driver=new ChromeDriver();
	 driver.get("https://rishiherbalindia.linker.store/");
	 driver.manage().window().maximize();
 }
 @Parameters({"e","p"})
 @Test
 public void test(String e,String p)
 {   
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	 driver.findElement(By.xpath("/html/body/div/header/div/div/div/div[1]/div[2]/div/ul/li[1]/a/span")).click();
	 driver.findElement(By.linkText("Log In")).click();
	 driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys(e);
	 driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys(p);
	 driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
 }
 @AfterTest
 public void close()
 {
	 driver.close();
 }
}


//package testNGpgm;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//
//public class RishiHerb {
//	ChromeDriver driver;
//	
//	@BeforeTest
//	public void setUp() {
//		driver=new ChromeDriver();
//		driver.get("https://rishiherbalindia.linker.store/");
//		driver.manage().window().maximize();
//	}
//	
//	@Parameters({"e","p"})
//	@Test
//	public void rishiHerbal(String e, String p) {
//		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a")).click();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.findElement(By.linkText("Log In")).click();
//		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys(e);
//		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys(p);
//		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
//	}
//
//}
