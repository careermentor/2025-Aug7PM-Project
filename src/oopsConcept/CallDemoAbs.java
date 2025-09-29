package oopsConcept;

public class CallDemoAbs extends DemoAbs
{

	
	public void m2() {
		
		System.out.println("this is my password");
	}

	public static void main(String[] args) {
		
		CallDemoAbs cda = new CallDemoAbs();
		cda.m1();
		cda.m2();
		
	}
	
}
