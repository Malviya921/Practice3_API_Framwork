package workfromhome.Utils;

import groovy.lang.GString;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class UtilsExcel {
    //

    public static String file_Name ="src/test/Resources/Book1.xlsx";
    static Workbook book;
    static Sheet sheet;

    public static Object[][] getTestData(String sheetname) {
        FileInputStream file =  null;
        try{
            file = new FileInputStream(file_Name);
        }catch (FileNotFoundException e){
            e.printStackTrace();
        }
        try {
            book = WorkbookFactory.create(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        sheet = book.getSheet(sheetname);

        Object[][] data = new Object[sheet.getLastRowNum()] [sheet.getRow(0).getLastCellNum()]; // this is dynamic indexing [i][j]

        for (int i=0; i < sheet.getLastRowNum(); i++){
            for (int j=0; j < sheet.getRow(0).getLastCellNum(); j++){
                data[i][j] = sheet.getRow(i+1).getCell(j).toString();
            }
        }
        return data;
    }

    @DataProvider(name = "getData")
    public Object[][] getData(){
        // In Future I can write logic to select which sheet I want to open.
        // Ask user which sheet to open
        // Data.propeties -> sheet1 or sheet2
        // Sheet1 - u/ p - QA
        // Sheet2 -> u/ p - Prod
        return getTestData("Sheet1");
    }
}
