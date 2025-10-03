package data;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    // Invalid Employee data: firstName, middleName, lastName
    @DataProvider(name = "invalidEmployeesData")
    public Object[][] invalidEmployees() {
        return new Object[][] {
                {"  ", "mohamed", "shafey"},
                {"####", "Saeed", "mohamed"},
                {"Farah", "Saeed", "  "},
                {"123", "456", "789"},
                {"<script>", "Saeed", "Ghamdi"},
                {"", "", ""},
                {"            ", "           ", "                "}
        };
    }

    // Invalid User data: employeeFullName, username, password
    @DataProvider(name = "invalidUsersData")
    public Object[][] invalidUsers() {
        return new Object[][] {
                {"Employee Name Hint", "", "Farah12345"},
                {"Employee Name Hint", "FarahUser", ""},
                {"Employee Name Hint", "Invalid@User", "123"},
                {"        ", "       ", "      "},
                {"", "", ""}
        };
    }

    // Invalid Login credentials: username, password
    @DataProvider(name = "invalidNewUserLoginsData")
    public Object[][] invalidNewUserLogins() {
        return new Object[][] {
                {"wrongUser1", "Farah12345"},
                {"FarahUser", "Farah555"},
                {"", "Farah12345"},
                {"FarahUser", ""},
                {"", ""},
                {"      ", "     "}
        };
    }
}
