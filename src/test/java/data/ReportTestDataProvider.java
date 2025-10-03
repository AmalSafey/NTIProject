package data;

import org.testng.annotations.DataProvider;

public class ReportTestDataProvider {


    @DataProvider(name = "nonExistentReports")
    public Object[][] nonExistentReports() {
        return new Object[][] {
                {""},
                {"NonExistentReport9999"},
                {"12345 Invalid Report Name"},
                {"ReportTest Automation Only"},
                {"<script> Malicious Search"},
                {"Report That Does Not Exist ABC"},
                {"                     "}

        };
    }


    @DataProvider(name = "existingReportsPartial")
    public Object[][] existingReportsPartial() {
        return new Object[][] {
                {"E"},
                {"          "},
        };
    }
}