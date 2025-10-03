package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMReportsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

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


    public PIMReportsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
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

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}