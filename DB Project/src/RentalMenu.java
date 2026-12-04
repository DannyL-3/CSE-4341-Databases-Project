import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RentalMenu {

    public static void rentRobot(BufferedReader in, PrintWriter out) throws IOException {
        int rentalID = InputValidator.notNullIntInput("Enter the rental ID: ");
        int customerID = InputValidator.notNullIntInput("Enter the customer ID: ");
        int robotID = InputValidator.notNullIntInput("Enter the robot ID: ");
        String dueDate = InputValidator.dateInput("Enter the due date (YYYYMMDD): ");
        double rentalFees = InputValidator.doubleInput("Enter the rental fees: ");

        String insertRental = "INSERT INTO Rentals "
                + "(RentalID, Checkouts, DueDates, RentalFees, CustomerID) "
                + "SELECT ?, ?, ?, ?, ? "
                + "WHERE EXISTS "
                + "(SELECT 1 FROM Customer WHERE UserID = ?)";

        String updateAsset = "UPDATE FacilityAsset SET RentalID = ? "
                + "WHERE SerialNumber = "
                + "(SELECT SerialNumber FROM Robot WHERE RobotID = ?)";

        String updateRobot = "UPDATE Robot SET Status = ? "
                + "WHERE RobotID = ? AND Status = 'Available'";

        try (PreparedStatement rentalStatement = SQLManager.conn.prepareStatement(insertRental);
                PreparedStatement assetStatement = SQLManager.conn.prepareStatement(updateAsset);
                PreparedStatement robotStatement = SQLManager.conn.prepareStatement(updateRobot)) {

            rentalStatement.setInt(1, rentalID);
            rentalStatement.setInt(2, 1);
            rentalStatement.setString(3, dueDate);
            rentalStatement.setDouble(4, rentalFees);
            rentalStatement.setInt(5, customerID);
            rentalStatement.setInt(6, customerID);

            assetStatement.setInt(1, rentalID);
            assetStatement.setInt(2, robotID);

            robotStatement.setString(1, "Rented");
            robotStatement.setInt(2, robotID);

            SQLManager.transactionUpdate(rentalStatement, assetStatement, robotStatement);

        } catch (SQLException e) {
            System.out.println("Error preparing statements: " + e.getMessage());
        }
    }

    public static void returnRobot(BufferedReader in, PrintWriter out) throws IOException {
        int rentalID = InputValidator.notNullIntInput("Enter the rental ID: ");
        int robotID = InputValidator.notNullIntInput("Enter the robot ID: ");

        String updateRobot = "UPDATE Robot SET Status = ? "
                + "WHERE RobotID = ? AND Status = 'Rented' "
                + "AND SerialNumber IN "
                + "(SELECT SerialNumber FROM FacilityAsset "
                + "WHERE RentalID = ?)";

        try (PreparedStatement robotStatement = SQLManager.conn.prepareStatement(updateRobot)) {

            robotStatement.setString(1, "Available");
            robotStatement.setInt(2, robotID);
            robotStatement.setInt(3, rentalID);

            SQLManager.transactionUpdate(robotStatement);

        } catch (SQLException e) {
            System.out.println("Error preparing statements: " + e.getMessage());
        }
    }

    public static void scheduleDelivery(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID: ");
        int carID = InputValidator.notNullIntInput("Enter the driverless car ID: ");
        String sql = "INSERT INTO DeliverRetrieve (RobotID, CarID) "
                + "SELECT ?, ? "
                + "WHERE EXISTS "
                + "(SELECT 1 FROM Robot WHERE RobotID = ?) "
                + "AND EXISTS "
                + "(SELECT 1 FROM DriverlessCars WHERE CarID = ?) "
                + "AND NOT EXISTS "
                + "(SELECT 1 FROM DeliverRetrieve WHERE CarID = ?)";

        SQLManager.ps_Update(sql, robotID, carID, robotID, carID, carID);
    }

    public static void schedulePickup(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID: ");
        int carID = InputValidator.notNullIntInput("Enter the driverless car ID: ");
        String sql = "INSERT INTO DeliverRetrieve (RobotID, CarID) "
                + "SELECT ?, ? "
                + "WHERE EXISTS "
                + "(SELECT 1 FROM Robot WHERE RobotID = ?) "
                + "AND EXISTS "
                + "(SELECT 1 FROM DriverlessCars WHERE CarID = ?) "
                + "AND NOT EXISTS "
                + "(SELECT 1 FROM DeliverRetrieve WHERE CarID = ?)";

        SQLManager.ps_Update(sql, robotID, carID, robotID, carID, carID);
    }

    public static void finishTransportation(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID: ");

        String sql = "DELETE FROM DeliverRetrieve WHERE RobotID = ?";

        SQLManager.ps_Update(sql, robotID);
    }

    public static void rentalMenu(BufferedReader in, PrintWriter out) throws IOException {
        boolean rentalMenuRunning = true;

        while (rentalMenuRunning) {
            out.println("\n--- Rental Management ---");
            out.println("1. Rent Robot");
            out.println("2. Return Robot");
            out.println("3. Schedule Delivery");
            out.println("4. Schedule Pickup");
            out.println("5. Finish Delivery/Pickup");
            out.println("0. Back to Main Menu");

            try {
                int userInput = Integer.parseInt(InputValidator.stringInput("\nEnter: "));

                switch (userInput) {
                    case 1: {
                        rentRobot(in, out);
                        break;
                    }
                    case 2: {
                        returnRobot(in, out);
                        break;
                    }
                    case 3: {
                        scheduleDelivery(in, out);
                        break;
                    }
                    case 4: {
                        schedulePickup(in, out);
                        break;
                    }
                    case 5: {
                        finishTransportation(in, out);
                        break;
                    }
                    case 0: {
                        rentalMenuRunning = false;
                        break;
                    }
                    default: {
                        out.println("Invalid input.");
                    }
                }
            } catch (NumberFormatException e) {
                out.println("Invalid input.");
            }
        }
    }
}