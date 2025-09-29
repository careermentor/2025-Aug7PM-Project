package firstpkg;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class FileHandling_Excel 
{

	public static void readexceldata() throws Exception
	{
		File f = new File("./TestData/abc.xlsx");
		
		FileInputStream fis = new FileInputStream(f);
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sh1 = wb.getSheet("data");
		
		int nr = sh1.getPhysicalNumberOfRows();  //3
		
		for(int i=0; i<nr; i++)
		{
			XSSFRow row = sh1.getRow(i);  //i=0
			
		
			
			int nc = row.getPhysicalNumberOfCells(); //nc=2
						
			for(int j=0; j<nc; j++)
			{
				XSSFCell col = row.getCell(j);
				
				
				
				if(col.getCellType()==CellType.NUMERIC)
				{
					System.out.print(col.getNumericCellValue() + "     ");
				}
				
				else if(col.getCellType()==CellType.STRING)
				{
					System.out.print(col.getStringCellValue() + "     ");
				}
				
				else if(col.getCellType()==CellType.BOOLEAN)
				{
					System.out.print(col.getBooleanCellValue() + "     ");
				}
				
				else
				{
					System.out.print(col.getDateCellValue() + "     ");
				}
			}
			
			System.out.println();
			
		}
		
		/*
		
		XSSFRow row1 = sh1.getRow(0);  //first row
		XSSFCell col1 = row1.getCell(0);
		XSSFCell col2 = row1.getCell(1);
		
		String firstrowcol1 = col1.getStringCellValue();
		
		System.out.print(firstrowcol1 + "       ");
		System.out.print(col2.getStringCellValue());
		
		System.out.println();  //next line
		
		XSSFRow row2 = sh1.getRow(1);  //second row
		XSSFCell col21 = row2.getCell(0);
		XSSFCell col22 = row2.getCell(1);
		System.out.print(col21.getStringCellValue() + "     ");
		System.out.print(col22.getStringCellValue());
		
		*/
	}
	
	public static void main(String[] args) throws Exception {
		
		readexceldata();
	}
	
}
