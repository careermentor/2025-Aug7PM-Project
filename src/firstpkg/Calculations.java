package firstpkg;

import org.testng.annotations.Test;

public class Calculations 
{

	
	public Calculations()
	{
		int a = 20; 
		
		int b = 30;
		int c = a+b;
		System.out.println("constructor's sum of a&b: " + c);
		
	}

	
	public Calculations(int a, int b)
	{
		int c = a+b;
		System.out.println("Constructor's addition of a&b: " + c);
		
	}
	
	public Calculations(int a, float b)
	{
		float c = a+b;
		System.out.println("Constructor's addition of a&b: " + c);
		
	}
	
	public int sum()
	{
		int a = 20; 
		int b = 30;
		int c = a+b;
		float d = 20.5f;
		char e = 'Z';
		String name = "java";
	
		System.out.println("this is sum of a&b: " + c);
		return c;
		
	}
	
	public int add(int a, int b)
	{
		int c = a+b;
		System.out.println("addition of a&b: " + c);
		return c;
	}
	
	//30,40,50
	//y=30+40
	//y+50
	
	
	
	public static void main(String[] args) 
	{
	
		Calculations cal1 = new Calculations();
		Calculations cal2 = new Calculations(20,30);  //constructor will be called automatically
		
		
		cal2.sum();
		
		cal2.add(30, 40);
	
	
	}
	
}
