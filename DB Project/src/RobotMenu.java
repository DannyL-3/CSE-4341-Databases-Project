import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.IOException;

public class RobotMenu {
    public static void addRobot(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID: ");
        int serialNumber = InputValidator.notNullIntInput("Enter the serial number: ");
        String name = InputValidator.stringInput("Enter the name: ");
        String status = InputValidator.stringInput("Enter the status: ");
        Double batteryAutonomy = InputValidator.doubleInput("Enter the battery autonomy: ");
        String sensorSuite = InputValidator.stringInput("Enter the sensor suite: ");
        String primaryFunction = InputValidator.stringInput("Enter the primary function: ");
        String updateStatus = InputValidator.stringInput("Enter the update status: ");

        String sql = "INSERT INTO Robot "
                + "(RobotID, SerialNumber, Name, Status, BatteryAutononomy, "
                + "SensorSuite, PrimaryFunction, UpdateStatus) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        SQLManager.ps_Update(sql, robotID, serialNumber, name, status,
                batteryAutonomy, sensorSuite, primaryFunction, updateStatus);
    }

    public static void editRobot(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID of the robot you wish to edit: ");

        out.println("What do you want to edit?");
        out.println("1. Name");
        out.println("2. Serial Number");
        out.println("3. Status");
        out.println("4. Battery Autonomy");
        out.println("5. Sensor Suite");
        out.println("6. Primary Function");
        out.println("7. Update Status");
        out.println("0. Cancel");

        int userInput = InputValidator.notNullIntInput("\nEnter: ");

        switch (userInput) {
            case 1: {
                String name = InputValidator.stringInput("Enter the new name: ");

                String sql = "UPDATE Robot SET Name = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, name, robotID);
                break;
            }
            case 2: {
                int serialNumber = InputValidator.notNullIntInput("Enter the new serial number: ");

                String sql = "UPDATE Robot SET SerialNumber = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, serialNumber, robotID);
                break;
            }
            case 3: {
                String status = InputValidator.stringInput("Enter the new status: ");

                String sql = "UPDATE Robot SET Status = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, status, robotID);
                break;
            }
            case 4: {
                Double batteryAutonomy = InputValidator.doubleInput("Enter the new battery autonomy: ");

                String sql = "UPDATE Robot SET BatteryAutononomy = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, batteryAutonomy, robotID);
                break;
            }
            case 5: {
                String sensorSuite = InputValidator.stringInput("Enter the new sensor suite: ");

                String sql = "UPDATE Robot SET SensorSuite = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, sensorSuite, robotID);
                break;
            }
            case 6: {
                String primaryFunction = InputValidator.stringInput("Enter the new primary function: ");

                String sql = "UPDATE Robot SET PrimaryFunction = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, primaryFunction, robotID);
                break;
            }
            case 7: {
                String updateStatus = InputValidator.stringInput("Enter the new update status: ");

                String sql = "UPDATE Robot SET UpdateStatus = ? WHERE RobotID = ?";
                SQLManager.ps_Update(sql, updateStatus, robotID);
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

    public static void deleteRobot(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID of the robot you wish to delete: ");

        String sql = "DELETE FROM Robot WHERE RobotID = ?";
        SQLManager.ps_Update(sql, robotID);
    }

    public static void searchRobot(BufferedReader in, PrintWriter out) throws IOException {
        int robotID = InputValidator.notNullIntInput("Enter the robot ID of the robot you wish to find: ");

        String sql = "SELECT * FROM Robot WHERE RobotID = ?";
        SQLManager.ps_Search(sql, robotID);
    }

    public static void robotMenu(BufferedReader in, PrintWriter out) throws IOException {
        boolean robotMenuRunning = true;

        while (robotMenuRunning) {
            out.println("----Robot Management System---");
            out.println("1. Add Robot");
            out.println("2. Edit Robot");
            out.println("3. Delete Robot");
            out.println("4. Search Robot");
            out.println("0. Back to Main Menu");

            try {
                int userInput = Integer.parseInt(
                        InputValidator.stringInput("\nEnter: "));

                switch (userInput) {
                    case 1: {
                        addRobot(in, out);
                        break;
                    }
                    case 2: {
                        editRobot(in, out);
                        break;
                    }
                    case 3: {
                        deleteRobot(in, out);
                        break;
                    }
                    case 4: {
                        searchRobot(in, out);
                        break;
                    }
                    case 0: {
                        robotMenuRunning = false;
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