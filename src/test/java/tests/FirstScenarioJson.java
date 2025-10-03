package tests;

import base.BaseTest;
import models.EmployeeData;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonUtils;

import java.util.List;

public class FirstScenarioJson extends BaseTest {

    @DataProvider(name = "employeeData")
    public Object[][] employeeDataProvider() {
        List<EmployeeData> employees = JsonUtils.readEmployeeData("src/testdata/employees.json");
        Object[][] data = new Object[employees.size()][1];
        for (int i = 0; i < employees.size(); i++) {
            data[i][0] = employees.get(i);
        }
        return data;
    }

    @Test(dataProvider = "employeeData")
    public void testEmployeeFlow(EmployeeData emp) throws InterruptedException {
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

        Thread.sleep(2000);
        String[] validations = {
                addEmployeePage.getFirstNameValidationMessage(),
                addEmployeePage.getLastNameValidationMessage(),
                addEmployeePage.getUsernameValidationMessage(),
                addEmployeePage.getPasswordValidationMessage()
        };

        boolean hasValidation = false;
        for (String msg : validations) {
            if (msg.contains("Required") ||
                    msg.equals("Username already exists")||
                    msg.contains("Employee Id already exists") ||
                    msg.contains("Should be at least 5 characters") ||
                    msg.contains("Should have at least 7 characters") ||
                    msg.contains("Passwords do not match")) {
                hasValidation = true;
                break;
            }
        }
        System.out.println("Validation for " + emp.username + " : " + hasValidation);
        softAssert.assertTrue(hasValidation, "No validation message for employee: " + emp.username);

        dashboardPage.logout();

        if (!hasValidation) {
            loginPage.login(emp.username, emp.password);
            softAssert.assertTrue(dashboardPage.isDashboardVisible(), "New employee login failed");
            dashboardPage.logout();
        }

        loginPage.login("Admin", "admin123");

        softAssert.assertAll();
    }
}
