package secondPkg;

import firstpkg.FirstClass;

public class SecondClass
{

	public static void main(String[] args) 
	{
		FirstClass abc = new FirstClass();
		
		abc.printValues();
		abc.printLoc();
		
		System.out.println(abc.loc);
		
		/*
		int a=10;
		float b=10.5f;
		char c='X';
		String d = "Java";
		boolean e = true;
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		*/
	}

}
