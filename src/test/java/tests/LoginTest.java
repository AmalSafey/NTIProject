package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.AddUserPage;
import pages.DashboardPage;
import pages.LoginPage;

import java.util.List;

public class LoginTest extends BaseTest {


    private final String EMP_FIRST_NAME = "Farah";
    private final String EMP_MIDDLE_NAME = "Saeed";
    private final String EMP_LAST_NAME = "Ghamdi";
    private final String FULL_EMPLOYEE_NAME = EMP_FIRST_NAME + " " + EMP_MIDDLE_NAME + " " + EMP_LAST_NAME;

    private final String EMP_USERNAME = "Farahuser";
    private final String LOGIN_PASSWORD = "Farah12345";
    private final String NEW_ADMIN_USERNAME = "NewFarahAdmin10";

    @Test
    public void fullEmployeeAndUserFlow() {
        LoginPage loginPage = new LoginPage(driver, wait);
        DashboardPage dashboardPage = new DashboardPage(driver, wait);
        AddEmployeePage addEmployeePage = new AddEmployeePage(driver, wait);
        AddUserPage addUserPage = new AddUserPage(driver, wait);

        loginPage.login("Admin", "admin123");

        dashboardPage.clickPIMMenu();
        addEmployeePage.navigateToAddEmployee();
        addEmployeePage.fillEmployeeDetails(EMP_FIRST_NAME, EMP_MIDDLE_NAME, EMP_LAST_NAME);
        addEmployeePage.activateLoginDetails(EMP_USERNAME, LOGIN_PASSWORD);
        addEmployeePage.clickSave();
        dashboardPage.waitForSaveSuccess();

        dashboardPage.navigateToUsersPage();
        addUserPage.clickAddButton();
        addUserPage.selectUserRoleAndStatus(FULL_EMPLOYEE_NAME, NEW_ADMIN_USERNAME, LOGIN_PASSWORD);
        dashboardPage.waitForSaveSuccess();
        dashboardPage.logout();

        loginPage.login(EMP_USERNAME, LOGIN_PASSWORD);

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Login with new ESS user failed!");

        List<WebElement> menus = dashboardPage.getMainMenuItems();
        boolean hasAdminMenu = menus.stream().anyMatch(m -> m.getText().equals("Admin"));
        Assert.assertFalse(hasAdminMenu, "ESS user should NOT see Admin menu!");
    }
}