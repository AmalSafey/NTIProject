

package models;

public class EmployeeData {
    public String firstName;
    public String middleName;
    public String lastName;
    public String username;
    public String password;
    public String newAdminUsername;
    public String newAdminPassword;

    public EmployeeData() {}

    public EmployeeData(String firstName, String middleName, String lastName,
                        String username, String password, String newAdminUsername, String newAdminPassword) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.newAdminUsername = newAdminUsername;
        this.newAdminPassword = newAdminPassword;
    }
}
