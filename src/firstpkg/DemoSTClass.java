package firstpkg;

public class DemoSTClass 
{
	
	static int x =100;

	public void m1()
	{
		System.out.println("this os non-static method");
		System.out.println(x);
	}
	
	
	public static void m2()
	{
		System.out.println("this os static method");
		System.out.println(x);
	}

	public static void main(String[] args) 
	{
		DemoSTClass ds = new DemoSTClass();
		ds.m1();
		
		m2();
		
		System.out.println(x);
		
	}
}
