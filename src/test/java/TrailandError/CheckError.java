package TrailandError;


import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;

import groovy.transform.ToString;

public class CheckError {

	public static void main(String[] args) throws FileNotFoundException, IOException, FilloException {
		// TODO Auto-generated method stub
		Cell cell2Update;
		String strLV_Pre_St;
		try {
			String currentDirectory = System.getProperty("user.dir");
			String FullPath = currentDirectory + "/Execution_Summary/Execution_Summary_Report.xlsx";
			Fillo fillo = new Fillo();
			Connection connection = fillo.getConnection(FullPath);
			String StrQuery;
			StrQuery = "DELETE FROM Summary_Report WHERE Test_Script_Name='Production_HealthCheck_02_09_24_17_06_17'";
			connection.executeUpdate(StrQuery);
			connection.close();
//			FileInputStream inputStream = new FileInputStream(new File(FullPath));
//            Workbook workbook = WorkbookFactory.create(inputStream); 
//            Sheet sheet = workbook.getSheet("Summary_Report");
//            int rowCount = sheet.getLastRowNum(); 
//            int i=1;
//            for (Row row : sheet) {
//            	try {
//					cell2Update = sheet.getRow(i).getCell(1);
//					strLV_Pre_St = cell2Update.getStringCellValue();
//					System.out.println(strLV_Pre_St);
//				} catch (Exception e) {
//					//sheet.removeRow(row);
//				}
//            i=i++;
//            }
            
//			Workbook wb = WorkbookFactory.create(new FileInputStream(FullPath));
//			Sheet sheet = wb.getSheet("Summary_Report");
//			System.out.println(sheet.getLastRowNum());
//			for (Row row : sheet) {
//				System.out.println(row.getLastCellNum());
//				System.out.println(row.getCell(0));
//				//System.out.println(isRowEmpty(row));
//				if (isRowEmpty(row)) {
//					sheet.removeRow(row);
//				}
		 }catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private static boolean isRowEmpty(Row row) {
		boolean isEmpty = true;
		DataFormatter dataFormatter = new DataFormatter();

		if (row != null) {
			for (Cell cell : row) {
				//System.out.println(cell.getStringCellValue());
				if (dataFormatter.formatCellValue(cell).trim().length() > 0) {
					//System.out.println(dataFormatter.formatCellValue(cell).trim().length());
					isEmpty = false;
					break;
				}
			}
		}

		return isEmpty;
	}

	

       
	
}
	

