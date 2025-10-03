
package utils;

import models.EmployeeData;
import models.ReportData;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;



    public class ExcelUtils {

        public static   List<ReportData> readReportData(String filePath) {
            List<ReportData> reports = new ArrayList<>();

            try (FileInputStream file = new FileInputStream(new File(filePath));
                 Workbook workbook = new XSSFWorkbook(file)) {

                Sheet sheet = workbook.getSheetAt(0);
                DataFormatter formatter = new DataFormatter();

                for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    if (row == null) continue;

                    String partialReportName = formatter.formatCellValue(
                            row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                    ).trim();

                    if (!partialReportName.isEmpty()) {
                        reports.add(new ReportData(partialReportName));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            return reports;
        }




    public static List<EmployeeData> readEmployeeData(String filePath) {
        List<EmployeeData> employees = new ArrayList<>();

        try (FileInputStream file = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(file)) {

            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String firstName = formatter.formatCellValue(row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
                String middleName = formatter.formatCellValue(row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
                String lastName = formatter.formatCellValue(row.getCell(2, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
                String username = formatter.formatCellValue(row.getCell(3, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
                String password = formatter.formatCellValue(row.getCell(4, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
                String newAdminUsername = formatter.formatCellValue(row.getCell(5, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
                String newAdminPassword = formatter.formatCellValue(row.getCell(6, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();

                employees.add(new EmployeeData(firstName, middleName, lastName, username, password, newAdminUsername, newAdminPassword));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employees;
    }
}

