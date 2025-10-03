package tests;

import data.ReportTestDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeReportSearchTest extends ReportTest {

    private final By tableLoader = By.xpath("//div[@class='oxd-table-loader']");

    @Test(dataProvider = "nonExistentReports", dataProviderClass = ReportTestDataProvider.class, priority = 1)
    public void testSearchNonExistentReport(String reportName) {

        loginAndNavigateToReportPage();

        selectReportAndSearch(reportName);


        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(tableLoader));
        } catch (Exception ignored) {

        }


        boolean isNoRecordsMessageDisplayed = driver.findElements(noRecordsFoundMessage).size() > 0;

        Assert.assertTrue(isNoRecordsMessageDisplayed,
                " 'No Records Found': " + reportName );
    }
}