package tests;

import base.BaseTest;
import models.EmployeeData;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ExcelUtils;

import java.util.List;

public class FirstScenarioExcel extends BaseTest {

    @DataProvider(name = "employeeData")
    public Object[][] employeeDataProvider() {
        List<EmployeeData> employees = ExcelUtils.readEmployeeData("C:\\Users\\Amal\\Documents\\FirstScenario.xlsx");
        Object[][] data = new Object[employees.size()][1];
        for (int i = 0; i < employees.size(); i++) {
            data[i][0] = employees.get(i);
        }
        return data;
    }

    @Test(dataProvider = "employeeData")
    public void testFieldValidations(EmployeeData emp) {
        SoftAssert softAssert = new SoftAssert();

        LoginPage loginPage = new LoginPage(driver, wait);
        DashboardPage dashboardPage = new DashboardPage(driver, wait);
        AddEmployeePage addEmployeePage = new AddEmployeePage(driver, wait);

        loginPage.login("Admin", "admin123");
        dashboardPage.clickPIMMenu();
        addEmployeePage.navigateToAddEmployee();
        addEmployeePage.fillEmployeeDetails(emp.firstName, emp.middleName, emp.lastName);
        addEmployeePage.activateLoginDetails(emp.username, emp.password);
        addEmployeePage.clickSave();

        String firstNameMsg = addEmployeePage.getFirstNameValidationMessage();
        String lastNameMsg = addEmployeePage.getLastNameValidationMessage();
        String usernameMsg = addEmployeePage.getUsernameValidationMessage();
        String passwordMsg = addEmployeePage.getPasswordValidationMessage();

        softAssert.assertTrue(firstNameMsg.contains("Required") || firstNameMsg.isEmpty(), "First Name validation failed");
        softAssert.assertTrue(lastNameMsg.contains("Required") || lastNameMsg.isEmpty(), "Last Name validation failed");
        softAssert.assertTrue(usernameMsg.contains("Should") || usernameMsg.contains("exists") || usernameMsg.isEmpty(), "Username validation failed");
        softAssert.assertTrue(passwordMsg.contains("Should") || passwordMsg.contains("lower-case") || passwordMsg.isEmpty(), "Password validation failed");

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        softAssert.assertAll();
    }
}
