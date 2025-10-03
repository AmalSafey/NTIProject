package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class DashboardPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By pimMenu = By.xpath("//span[text()='PIM']");
    private final By adminMenu = By.xpath("//span[text()='Admin']");
    private final By userManagementSubMenu = By.xpath("//span[text()='User Management ']");
    private final By usersSubLink = By.xpath("//a[text()='Users']");
    private final By userDropdownName = By.xpath("//p[@class='oxd-userdropdown-name']");
    private final By logoutLink = By.xpath("//a[text()='Logout']");
    private final By dashboardTitle = By.xpath("//h6[text()='Dashboard']");
    private final By mainMenuLinks = By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']");
    private final By reportsLink = By.xpath("//a[text()='Reports']");
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");


    private final By successMessageLocator = By.xpath("//div[@id='oxd-toaster_1']//p[contains(text(),'Successfully')]");
    private final By errorMessageLocator = By.xpath("//div[@id='oxd-toaster_1']//p[contains(text(),'Error')]");


    public DashboardPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickPIMMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
    }

    public void navigateToUsersPage() {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(userManagementSubMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(usersSubLink)).click();
    }

    public boolean isDashboardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardTitle)).isDisplayed();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdownName)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public List<WebElement> getMainMenuItems() {
        return driver.findElements(mainMenuLinks);
    }

    public boolean isDashboardVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean waitForSaveSuccess() {
        WebDriverWait toastWait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            toastWait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(successMessageLocator));

            return true;
        } catch (TimeoutException e) {

            if (driver.findElements(errorMessageLocator).size() > 0) {
                System.err.println("ALERT: Save failed! Error message found instead of success.");
            }

            return false;
        }
    }
    public boolean waitForSaveSuccessWithPause(int millis) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Successfully')]")));

            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[contains(text(),'Successfully')]")));
            return true;
        } catch (Exception e) {
            System.out.println("Success toast not found or disappeared too quickly: " + e.getMessage());
            return false;
        }
    }
    public void navigateToReports() {
        clickPIMMenu();
        wait.until(ExpectedConditions.elementToBeClickable(reportsLink)).click();
    }

}