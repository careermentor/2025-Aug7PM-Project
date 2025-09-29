package oopsConcept;

public class QA2 extends QA1
{
	
	int x = 100;
	 int y = 19;
	
	
	public void printValeX()
	{
		final int x = 200;
		//x=300;
		System.out.println(x);  //200
		System.out.println(this.x);  //100
		System.out.println(super.x);
		
		this.y=20;
		
		System.out.println(this.y);
		
		super.sum(20, 30);
	}
	
	
	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("sum of a&b: "  +c );
		
		System.out.println(y);
	}
	
	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("subs of a&b: "  +c );
	}
	
	public static void main(String[] args) {
		
		QA2 q2 = new QA2();
	//	q2.subs(30, 40);
	//	q2.sum(20, 30);
		//q2.qa1im();
		
		q2.printValeX();
		q2.sum(20, 30);
	}


}
