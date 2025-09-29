package oopsConcept;

public class DemoEncap 
{

	 private int a = 20;
	 
	 private String name = "java";
	
	
	
	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public static void main(String[] args) 
	{
		
		DemoEncap de = new DemoEncap();
		System.out.println(de.getA());
	}



	public int getA() 
	{
		return a;
	}



	public void setA(int a) 
	{
		this.a = a;
	}
}
