package ExcelUse;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class Demo02 {
    public static void main(String[] args) {
        String pathname="test.xlsx";
        try(FileInputStream fis=new FileInputStream(pathname);
            Workbook workbook=new XSSFWorkbook(fis);){
        Sheet sheet=workbook.getSheetAt(0);
        for (Row row : sheet) {
            for(Cell cell : row) {
                System.out.println(cell+" ");
            }
            System.out.println();
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
