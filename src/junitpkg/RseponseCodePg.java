package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;


import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class RseponseCodePg 
{

  ChromeDriver driver;
	String link="https://www.facebook.com/";
  @Before
  public void setup()
  {
	  driver=new ChromeDriver();
	  driver.get("link");
  }
  @Test
  public void responsecode() throws Exception
  {
	 URI ob=new URI(link);
	 HttpURLConnection con= (HttpURLConnection)ob.toURL().openConnection(); // type Casting 
	 int code= con.getResponseCode();
	 System.out.println(code);
	 if(code==200)
	 {
		 System.out.println(link+"------> successful");
	 }
	 else
	 {
		 System.out.println("Failed");
	 }
  }
}
