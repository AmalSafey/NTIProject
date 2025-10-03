/*package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class AddUserPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By userRoleDropdown = By.xpath("//label[text()='User Role']/../following-sibling::div//i");
    private final By statusDropdown = By.xpath("//label[text()='Status']/../following-sibling::div");
    private final By employeeNameField = By.xpath("//input[@placeholder=\"Type for hints...\"]");
    private final By usernameField = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    private final By passwordField = By.xpath("//label[text()='Password']/../following-sibling::div/input");
    private final By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input");
    private final By saveButton = By.xpath("//button[text()=' Save ']");
    private final By dropdownOptions = By.xpath("//div[@role='listbox']//span");

    public AddUserPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }




    public void selectUserRoleAndStatus(String fullEmployeeName, String username, String password) {

        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        List<WebElement> roleOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        roleOptions.get(1).click();

        String firstName = fullEmployeeName.split(" ")[0];
        wait.until(ExpectedConditions.elementToBeClickable(employeeNameField)).sendKeys(firstName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='listbox']//span[text()='"+fullEmployeeName+"']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
        List<WebElement> statusOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        statusOptions.get(1).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField)).sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

}*/
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class AddUserPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By userRoleDropdown = By.xpath("//label[text()='User Role']/../following-sibling::div//i");
    private final By statusDropdown = By.xpath("//label[text()='Status']/../following-sibling::div");
    private final By employeeNameField = By.xpath("//input[@placeholder=\"Type for hints...\"]");
    private final By usernameField = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    private final By passwordField = By.xpath("//label[text()='Password']/../following-sibling::div/input");
    private final By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input");
    private final By saveButton = By.xpath("//button[text()=' Save ']");
    private final By dropdownOptions = By.xpath("//div[@role='listbox']//span");

    private final By usernameError = By.xpath("//label[text()='Username']/following::span[1]");
    private final By passwordError = By.xpath("//label[text()='Password']/following::span[1]");
    private final By confirmPasswordError = By.xpath("//label[text()='Confirm Password']/following::span[1]");

    public AddUserPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickAddButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void selectUserRoleAndStatus(String fullEmployeeName, String username, String password) {

        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        List<WebElement> roleOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        roleOptions.get(1).click();

        String firstName = fullEmployeeName.split(" ")[0];
        wait.until(ExpectedConditions.elementToBeClickable(employeeNameField)).sendKeys(firstName);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='listbox']//span[text()='"+fullEmployeeName+"']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
        List<WebElement> statusOptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        statusOptions.get(1).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField)).sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public boolean isValidationErrorDisplayed() {
        try {
            return (driver.findElements(usernameError).size() > 0 && driver.findElement(usernameError).isDisplayed()) ||
                    (driver.findElements(passwordError).size() > 0 && driver.findElement(passwordError).isDisplayed()) ||
                    (driver.findElements(confirmPasswordError).size() > 0 && driver.findElement(confirmPasswordError).isDisplayed());
        } catch (Exception e) {
            return false;
        }
    }

    public String getUsernameValidationMessage() {
        try {
            return driver.findElement(usernameError).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getPasswordValidationMessage() {
        try {
            return driver.findElement(passwordError).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getConfirmPasswordValidationMessage() {
        try {
            return driver.findElement(confirmPasswordError).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
