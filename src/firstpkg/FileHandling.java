package firstpkg;

import java.io.File;

import java.io.FileReader;
import java.util.Properties;


public class FileHandling 
{

	public static void readpropfile() throws Exception
	{
		FileReader fr = new FileReader("./TestData/data.properties");
		
		Properties prop = new Properties();
		
		prop.load(fr);
		System.out.println(prop.get("name"));
		System.out.println(prop.get("browsername"));
	}
	
	
	public static void readtextfile() throws Exception 
	{
		//File f = new File("C:\\TestData\\abc.txt");
		
		File f = new File("./TestData/abc.txt");
		
		FileReader fr = new FileReader(f);
		
		int r = fr.read();  //68
		
		while(r!=-1)
		{
			System.out.print((char)r);
			r = fr.read();
		}
		
		
		
	}
	
	public static void main(String[] args) throws Exception {
		
		readpropfile();
		
	}
	
}
