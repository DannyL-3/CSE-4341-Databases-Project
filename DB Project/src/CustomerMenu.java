import java.io.BufferedReader;
import java.io.PrintWriter;

import java.io.IOException;

public class CustomerMenu {
    public static void addCustomer(BufferedReader in, PrintWriter out) throws IOException {
        int userID = InputValidator.notNullIntInput("Enter the user ID: ");
        String fName = InputValidator.stringInput("Enter the first name: ");
        String lName = InputValidator.stringInput("Enter the last name: ");
        String Address = InputValidator.stringInput("Enter the address: ");
        String phoneNumber = InputValidator.stringInput("Enter the phone number: ");
        String email = InputValidator.stringInput("Enter the email: ");
        String startDate = InputValidator.dateInput("Enter the start date (YYYYMMDD): ");
        Double facilityDistance = InputValidator.doubleInput("Enter the facility distance: ");
        String status = InputValidator.stringInput("Enter the status: ");
        String facilityAddress = InputValidator.stringInput("Enter the facility address: ");
        int readinessID = InputValidator.notNullIntInput("Enter the readiness ID: ");

        String sql = "INSERT INTO Customer "
                + "(UserID, FirstName, LastName, Address, Phone, "
                + "Email, StartDate, FacilityDistance, Status, "
                + "FacilityAddress, ReadinessID) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        SQLManager.ps_Update(sql, userID, fName, lName,
                Address, phoneNumber, email,
                startDate == null ? null : startDate.toString(),
                facilityDistance, status, facilityAddress, readinessID);
    }

    public static void editCustomer(BufferedReader in, PrintWriter out) throws IOException {
        int userID = InputValidator.notNullIntInput("Enter the user ID of the customer you wish to edit: ");

        out.println("What do you want to edit?");
        out.println("1. First Name");
        out.println("2. Last Name");
        out.println("3. Address");
        out.println("4. Phone Number");
        out.println("5. Email");
        out.println("6. Start Date");
        out.println("7. Facility Distance");
        out.println("8. Status");
        out.println("9. Facility Address");
        out.println("10. Readiness ID");
        out.println("0. Cancel");

        int userInput = InputValidator.notNullIntInput("\nEnter: ");

        switch (userInput) {
            case 1: {
                String fName = InputValidator.stringInput("Enter the new first name: ");

                String sql = "UPDATE Customer SET FirstName = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, fName, userID);
                break;
            }
            case 2: {
                String lName = InputValidator.stringInput("Enter the new last name: ");

                String sql = "UPDATE Customer SET LastName = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, lName, userID);
                break;
            }
            case 3: {
                String Address = InputValidator.stringInput("Enter the new address: ");

                String sql = "UPDATE Customer SET Address = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, Address, userID);
                break;
            }
            case 4: {
                String phoneNumber = InputValidator.stringInput("Enter the new phone number: ");

                String sql = "UPDATE Customer SET Phone = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, phoneNumber, userID);
                break;
            }
            case 5: {
                String email = InputValidator.stringInput("Enter the new email: ");

                String sql = "UPDATE Customer SET Email = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, email, userID);
                break;
            }
            case 6: {
                String startDate = InputValidator.dateInput("Enter the new start date (YYYYMMDD): ");

                String sql = "UPDATE Customer SET StartDate = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql,
                        startDate == null ? null : startDate.toString(), userID);
                break;
            }
            case 7: {
                Double facilityDistance = InputValidator.doubleInput("Enter the new facility distance: ");

                String sql = "UPDATE Customer SET FacilityDistance = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, facilityDistance, userID);
                break;
            }
            case 8: {
                String status = InputValidator.stringInput("Enter the new status: ");

                String sql = "UPDATE Customer SET Status = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, status, userID);
                break;
            }
            case 9: {
                String facilityAddress = InputValidator.stringInput("Enter the new facility address: ");

                String sql = "UPDATE Customer SET FacilityAddress = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, facilityAddress, userID);
                break;
            }
            case 10: {
                int readinessID = InputValidator.notNullIntInput("Enter the new readiness ID: ");

                String sql = "UPDATE Customer SET ReadinessID = ? WHERE UserID = ?";
                SQLManager.ps_Update(sql, readinessID, userID);
                break;
            }
            case 0: {
                break;
            }
            default: {
                out.println("Invalid Input");
            }
        }
    }

    public static void deleteCustomer(BufferedReader in, PrintWriter out) throws IOException {
        int userID = InputValidator.notNullIntInput("Enter the user ID of the customer you wish to delete: ");

        String sql = "DELETE FROM Customer WHERE UserID = ?";
        SQLManager.ps_Update(sql, userID);
    }

    public static void searchCustomer(BufferedReader in, PrintWriter out) throws IOException {
        int userID = InputValidator.notNullIntInput("Enter the user ID of the customer you wish to find: ");

        String sql = "SELECT * FROM Customer WHERE UserID = ?";
        SQLManager.ps_Search(sql, userID);
    }

    public static void customerMenu(BufferedReader in, PrintWriter out) throws IOException {
        boolean customerMenuRunning = true;

        while (customerMenuRunning) {
            out.println("\n--- Customer Management ---");
            out.println("1. Add Customer");
            out.println("2. Edit Customer");
            out.println("3. Delete Customer");
            out.println("4. Search Customer");
            out.println("0. Back to Main Menu");

            try {
                int userInput = Integer.parseInt(
                        InputValidator.stringInput("\nEnter: "));

                switch (userInput) {
                    case 1: {
                        addCustomer(in, out);
                        break;
                    }
                    case 2: {
                        editCustomer(in, out);
                        break;
                    }
                    case 3: {
                        deleteCustomer(in, out);
                        break;
                    }
                    case 4: {
                        searchCustomer(in, out);
                        break;
                    }
                    case 0: {
                        customerMenuRunning = false;
                        break;
                    }
                    default: {
                        out.println("Invalid Input");
                    }
                }
            } catch (NumberFormatException e) {
                out.println("Invalid input.");
            }
        }
    }
}