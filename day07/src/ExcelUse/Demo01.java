package ExcelUse;



import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class Demo01 {
    public static void main(String[] args) throws IOException {
        //创建工作簿
        XSSFWorkbook workbook = new XSSFWorkbook();
        //创建工作表
        XSSFSheet sheet = workbook.createSheet("信息表");
        //创建行
        Row row = sheet.createRow(0);
        //创建单元格
        Cell cell0 = row.createCell(0);
        //写入数据
        cell0.setCellValue("JAVA");
        Cell cell1 = row.createCell(1);
        cell1.setCellValue("C++");

        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("HTML");
        row1.createCell(1).setCellValue("CSS");

        //输出
        OutputStream os = new FileOutputStream("write.xlsx");
        workbook.write(os);
        //关闭
        os.close();
        workbook.close();
        System.out.println("写出结束");
    }
}
