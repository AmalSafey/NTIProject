package tests;

import base.BaseTest;
import models.ReportData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonReader;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class ReportTestJson extends BaseTest {

    @DataProvider(name = "reportData")
    public Iterator<Object[]> getReportDataJson() {
        List<ReportData> data = JsonReader.readReportData("src/testdata/invalidReports.json");
        return data.stream().map(r -> new Object[]{r}).iterator();
    }

    @Test(dataProvider = "reportData")
    public void testInvalidReports(ReportData report) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver, wait);
        DashboardPage dashboardPage = new DashboardPage(driver, wait);

        loginPage.login("Admin", "admin123");

        dashboardPage.clickPIMMenu();
        dashboardPage.navigateToReports();

        WebElement reportInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Type for hints...']")));
        reportInput.clear();
        reportInput.sendKeys(report.getPartialReportName());

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Search ']"))).click();

        boolean invalidFound;
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[text()='Invalid']")));
            invalidFound = true;
        } catch (Exception e) {
            invalidFound = false;
        }

        Assert.assertTrue(invalidFound,
                "Expected invalid message for report: " + report.getPartialReportName());

        String date = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        System.out.println("Invalid Report \"" + report.getPartialReportName() + "\" handled correctly on " + date);
    }
}
