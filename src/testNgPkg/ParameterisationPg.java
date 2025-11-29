package testNgPkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationPg 
{
 @Parameters("v")	
 @Test
 public void testsMethod(String v)
{
	System.out.println("My name is "+ v);
}
}
