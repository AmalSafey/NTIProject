package utils;

import models.ReportData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelReader {

    public static List<ReportData> readReportData(String filePath) {
        List<ReportData> reportDataList = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            if (rows.hasNext()) rows.next();

            while (rows.hasNext()) {
                Row row = rows.next();
                Cell cell = row.getCell(0);

                if (cell != null) {
                    String reportName = formatter.formatCellValue(cell).trim();
                    if (!reportName.isEmpty()) {
                        reportDataList.add(new ReportData(reportName));
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return reportDataList;
    }
}
