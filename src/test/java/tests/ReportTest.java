
package tests;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ReportTest  {

    WebDriver driver;
    WebDriverWait wait;

    private final By usernameInput = By.xpath("//input[@placeholder='Username']");
    private final By passwordInput = By.xpath("//input[@placeholder='Password']");
    private final By submitButton = By.xpath("//button[@type='submit']");
    private final By pimLink = By.xpath("//span[text()='PIM']");
    private final By reportsLink = By.xpath("//a[text()='Reports']");
    private final By reportNameInput = By.xpath("//input[@placeholder='Type for hints...']");
    private final By searchButton = By.xpath("//button[text()=' Search ']");
    private final By reportIcon = By.xpath("//i[@class='oxd-icon bi-file-text-fill']");
    private final By fullScreenIcon = By.xpath("//i[@class=\"oxd-icon bi-arrows-fullscreen oxd-icon-button__icon --toggable-icon\"]");
    private final By hintsLocator = By.xpath("//div[@role='listbox']//span");
    protected final By noRecordsFoundMessage = By.xpath("//div[@class='orangehrm-paper-container']//span[text()='No Records Found']");



    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("printing.print_preview_sticky_settings.appState",
                "{\"recentDestinations\":[{\"id\":\"Save as PDF\",\"origin\":\"local\",\"account\":\"\"}]," +
                        "\"selectedDestinationId\":\"Save as PDF\",\"version\":2}");
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--kiosk-printing");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


    public void loginAndNavigateToReportPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys("Admin");
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys("admin123");
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(pimLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(reportsLink)).click();
    }

    public void selectReportAndSearch(String partialReportName) {
        WebElement inputBox = wait.until(ExpectedConditions.elementToBeClickable(reportNameInput));
        inputBox.sendKeys(partialReportName);

        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(hintsLocator));

        inputBox.sendKeys(Keys.ARROW_DOWN);
        inputBox.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchButton)).click();
    }

    public void openReportAndPrint() {
        wait.until(ExpectedConditions.elementToBeClickable(reportIcon)).click();

        wait.until(ExpectedConditions.elementToBeClickable(fullScreenIcon)).click();


        ((JavascriptExecutor) driver).executeScript("window.print();");


    }


    @Test
    public void testReportsAndGenerateDetailedPDF() throws Exception {

        loginAndNavigateToReportPage();
        selectReportAndSearch("E");
        openReportAndPrint();

        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        PDPageContentStream contentStream = new PDPageContentStream(document, page);

        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 20);
        contentStream.newLineAtOffset(180, 750);
        contentStream.showText("OrangeHRM - Employee Report");
        contentStream.endText();

        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA, 12);
        contentStream.newLineAtOffset(50, 700);
        contentStream.showText("Report Name: Employee Job Details");
        contentStream.endText();

        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA, 12);
        contentStream.newLineAtOffset(50, 680);
        String date = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        contentStream.showText("Generated on: " + date);
        contentStream.endText();

        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA, 12);
        contentStream.newLineAtOffset(50, 660);
        contentStream.showText("Generated by: Admin (Automation Test)");
        contentStream.endText();

        int startY = 620;
        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
        contentStream.newLineAtOffset(50, startY);
        contentStream.showText("Employee Name          Job Title                Status");
        contentStream.endText();

        String[][] employees = {
                {"John Smith", "Software Engineer", "Active"},
                {"Amal Shafey", "QA Tester", "Active"},
                {"Michael Brown", "Project Manager", "Inactive"}
        };

        int yPosition = startY - 20;
        for (String[] emp : employees) {
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA, 12);
            contentStream.newLineAtOffset(50, yPosition);
            contentStream.showText(String.format("%-20s %-25s %s", emp[0], emp[1], emp[2]));
            contentStream.endText();
            yPosition -= 20;
        }

        contentStream.beginText();
        contentStream.setFont(PDType1Font.HELVETICA_OBLIQUE, 11);
        contentStream.newLineAtOffset(50, yPosition - 30);
        contentStream.showText("Note: This is an auto-generated report using Selenium & PDFBox.");
        contentStream.endText();

        contentStream.close();

        String filePath = "C:/Users/Amal/Desktop/OrangeHRM_Report_Detailed.pdf";
        document.save(new File(filePath));
        document.close();

        System.out.println("Detailed PDF Generated Successfully at: " + filePath);
    }
}
