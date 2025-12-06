package utils;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

public class ExcelWriter {

    public static void writeCartSummary(String fileName, List<Map<String, String>> cartItems, String totalPrice) {
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            XSSFSheet sheet = workbook.createSheet("Cart Summary");

            // כותרת
            XSSFRow header = sheet.createRow(0);
            header.createCell(0).setCellValue("Product Name");
            header.createCell(1).setCellValue("Price");

            int rowIndex = 1;
            for (Map<String, String> item : cartItems) {
                XSSFRow row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(item.get("name"));
                row.createCell(1).setCellValue(item.get("price"));
            }

            // שורה אחרונה - סכום כולל
            XSSFRow totalRow = sheet.createRow(rowIndex + 1);
            totalRow.createCell(0).setCellValue("Total Price:");
            totalRow.createCell(1).setCellValue(totalPrice);

            // כתיבה לקובץ
            try (FileOutputStream out = new FileOutputStream(fileName)) {
                workbook.write(out);
            }

            System.out.println("Excel file created successfully: " + fileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
