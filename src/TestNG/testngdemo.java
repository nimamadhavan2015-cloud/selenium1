package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testngdemo {
	@BeforeTest
	public void setup()
	{
		System.out.println("browser open");
	}
	
@BeforeMethod
public void open()
{
	System.out.println("url");
}

@Test(priority=1,groups= {"sanity","smoke"})
public void test1()
{
	System.out.println("test1");
}
@Test(priority=2,groups= {"smoke"})
public void test2()
{
	System.out.println("test2");
}

@Test(priority=3,groups= {"regression","sanity"})
public void test3()
{
	System.out.println("test3");
}

@Test(groups= {"smoke"})
public void test4()
{
	System.out.println("test4");
}

@AfterMethod
public void aftermthd()
{
	System.out.println("after");
}

@AfterTest
public void aftertest()
{
	
System.out.println("testcompleted");
	
	
}
}
