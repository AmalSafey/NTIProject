package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployeePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private final By pimLink = By.xpath("//span[text()='PIM']");
    private final By addEmployeeLink = By.xpath("//a[text()='Add Employee']");
    private final By firstNameField = By.xpath("//input[@placeholder='First Name']");
    private final By middleNameField = By.xpath("//input[@placeholder='Middle Name']");
    private final By lastNameField = By.xpath("//input[@placeholder='Last Name']");

    private final By createLoginToggle = By.xpath("//span[contains(@class,'oxd-switch-input')]");
    private final By usernameField = By.xpath("//label[text()='Username']/../following-sibling::div/input");
    private final By passwordField = By.xpath("//label[text()='Password']/../following-sibling::div/input");
    private final By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");

    private final By usernameError = By.xpath("//label[text()='Username']/following::span[1]");
    private final By passwordError = By.xpath("//label[text()='Password']/following::span[1]");
    private final By confirmPasswordError = By.xpath("//label[text()='Confirm Password']/following::span[1]");

    private final By firstNameRequiredMsg = By.xpath("//label[text()='First Name']/following-sibling::span[text()='Required']");
    private final By lastNameRequiredMsg = By.xpath("//label[text()='Last Name']/following-sibling::span[text()='Required']");


    public AddEmployeePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void navigateToAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(pimLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
    }

    public void fillEmployeeDetails(String firstName, String middleName, String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(middleNameField)).sendKeys(middleName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).sendKeys(lastName);
    }

    public void enableAndFillLoginDetails(String username, String password, String confirmPassword) {
        wait.until(ExpectedConditions.elementToBeClickable(createLoginToggle)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField)).sendKeys(confirmPassword);
    }

    public void activateLoginDetails(String username, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(createLoginToggle)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordField)).sendKeys(password);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public String getUsernameValidationMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameError)).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getPasswordValidationMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getConfirmPasswordValidationMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPasswordError)).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getFirstNameValidationMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameRequiredMsg)).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
    public String getEmployeeIdExistsMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[contains(text(),'Employee Id already exists')]")
            )).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }


    public String getLastNameValidationMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameRequiredMsg)).getText().trim();
        } catch (Exception e) {
            return "";
        }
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

    public String getUsernameErrorMessage() {
        try {
            WebElement error = driver.findElement(By.xpath("//span[contains(text(),'Should be at least') or contains(text(),'already exists')]"));
            return error.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getPasswordErrorMessage() {
        try {
            WebElement error = driver.findElement(By.xpath("//span[contains(text(),'minimum 1 lower-case letter') or contains(text(),'at least 7 characters')]"));
            return error.getText();
        } catch (Exception e) {
            return "";
        }
    }


}