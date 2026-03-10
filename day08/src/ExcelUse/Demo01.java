package ExcelUse;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Demo01 {
    public static void main(String[] args) {
        String pathname="test.xlsx";

        try(OutputStream os=new FileOutputStream(pathname);
            XSSFWorkbook wookbook = new XSSFWorkbook();){

            CellStyle style = wookbook.createCellStyle();
            //设置水平居中
            style.setAlignment(HorizontalAlignment.CENTER);
            //设置字体
            Font font = wookbook.createFont();
            font.setBold(true);
            font.setColor(Font.COLOR_RED);
            style.setFont(font);

            //创建一个工作簿
            XSSFSheet sheet = wookbook.createSheet("优惠校验码");
            Row row = sheet.createRow(0);
            Cell cell0=row.createCell(0);
            cell0.setCellValue("序号");
            cell0.setCellStyle(style);

            Cell cell1=row.createCell(1);
            cell1.setCellValue("优惠码");
            cell1.setCellStyle(style);

            row.createCell(2).setCellValue("校验码");
            row.createCell(3).setCellValue("创建日期");

            for(int i=1;i<=1000;i++){
                Row row1=sheet.createRow(i);
                row1.createCell(0).setCellValue(i+"");
                String uuidString= UUID.randomUUID().toString();
                row1.createCell(1).setCellValue(uuidString.substring(0,8));
                row1.createCell(2).setCellValue(uuidString.substring(uuidString.length()-8));

                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                LocalDateTime now = LocalDateTime.now();
                row1.createCell(3).setCellValue(dtf.format(now));
            }
            wookbook.write(os);
            System.out.println("写出结束");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
