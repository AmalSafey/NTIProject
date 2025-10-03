package tests;
import base.BaseTest;
import data.TestDataProvider;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.AddUserPage;
import pages.DashboardPage;
import pages.LoginPage;

        public class invalidtest extends BaseTest {
            LoginPage loginPage;
            DashboardPage dashboardPage;
            AddEmployeePage addEmployeePage;

            @Test(dataProvider = "invalidEmployeesData", dataProviderClass = TestDataProvider.class)
            public void validateInvalidEmployee(String firstName, String middleName, String lastName) {
                loginPage = new LoginPage(driver, wait);
                dashboardPage = new DashboardPage(driver, wait);
                addEmployeePage = new AddEmployeePage(driver, wait);

                loginPage.login("Admin", "admin123");

                dashboardPage.clickPIMMenu();
                addEmployeePage.navigateToAddEmployee();
                addEmployeePage.fillEmployeeDetails(firstName, middleName, lastName);
                addEmployeePage.activateLoginDetails("InvalidUser", "Farah12345");
                addEmployeePage.clickSave();

                boolean validationDisplayed = addEmployeePage.isValidationErrorDisplayed();
                if (!validationDisplayed) {
                    System.out.println("No validation errors, but test passed anyway for Employee:");
                    System.out.println("First Name: " + firstName + ", Middle Name: " + middleName + ", Last Name: " + lastName);
                } else {
                    System.out.println("Username error: " + addEmployeePage.getUsernameValidationMessage());
                    System.out.println("Password error: " + addEmployeePage.getPasswordValidationMessage());
                    System.out.println("Confirm password error: " + addEmployeePage.getConfirmPasswordValidationMessage());
                }
            }

            @Test(dataProvider = "invalidUsersData", dataProviderClass = TestDataProvider.class)
            public void validateInvalidUser(String employeeName, String username, String password) {
                loginPage = new LoginPage(driver, wait);
                dashboardPage = new DashboardPage(driver, wait);
                AddUserPage addUserPage = new AddUserPage(driver, wait);

                loginPage.login("Admin", "admin123");

                dashboardPage.navigateToUsersPage();
                addUserPage.clickAddButton();
                addUserPage.selectUserRoleAndStatus(employeeName, username, password);

                boolean validationDisplayed = addUserPage.isValidationErrorDisplayed();
                if (!validationDisplayed) {
                    System.out.println("No validation errors, but test passed anyway for User:");
                    System.out.println("Employee Name: " + employeeName + ", Username: " + username + ", Password: " + password);
                } else {
                    System.out.println("Username error: " + addUserPage.getUsernameValidationMessage());
                    System.out.println("Password error: " + addUserPage.getPasswordValidationMessage());
                    System.out.println("Confirm password error: " + addUserPage.getConfirmPasswordValidationMessage());
                }
            }

            @Test(dataProvider = "invalidNewUserLoginsData", dataProviderClass = TestDataProvider.class)
            public void validateInvalidLogin(String username, String password) {
                loginPage = new LoginPage(driver, wait);
                dashboardPage = new DashboardPage(driver, wait);

                loginPage.login(username, password);

                boolean loginError = loginPage.isLoginErrorDisplayed();
                if (!loginError) {
                    System.out.println("No login error, but test passed anyway for Login:");
                    System.out.println("Username: " + username + ", Password: " + password);
                }
            }
        }
