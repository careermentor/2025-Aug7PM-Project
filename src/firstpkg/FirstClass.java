package firstpkg;

 public class FirstClass 
{

	//int a=10;
	float b=10.5f;
	char c='X';
	String d = "Java";
	boolean e = true;
	
	public String loc = "India";
	
	 public void printValues()
	{
		//System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
	}
	
	 public void printLoc()
	{
		System.out.println(loc);
	}
	
	public static void main(String[] args)
	{
		FirstClass fc = new FirstClass();
		
		Calculations cal = new Calculations();
		
		fc.printValues();
		fc.printLoc();
		
		System.out.println(fc.loc);
		
		//System.out.println(cal.a);
		
		DemoSTClass.m2();
		
	}
	
}
