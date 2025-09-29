package oopsConcept;

public class CallDemoInterface implements DemoInterface
{

	
	public void m1() {
		
		System.out.println("this is interface m1");
	}

	
	public void m2() {
	
		System.out.println("this is interface m2");
	}

	public static void main(String[] args) {
		
		CallDemoInterface cdi = new CallDemoInterface();
		cdi.m1();
		cdi.m2();
	}
	
	
}
