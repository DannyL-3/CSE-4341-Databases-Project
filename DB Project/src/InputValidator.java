import java.io.BufferedReader;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.io.IOException;

public class InputValidator {
    private static BufferedReader in;
    private static PrintWriter out;

    public static void initializeValidator(BufferedReader in, PrintWriter out) {
        InputValidator.in = in;
        InputValidator.out = out;
    }

    public static String stringInput(String prompt) throws IOException {
        out.print(prompt);
        out.flush();
        String userInput = in.readLine().trim();
        if (userInput.isEmpty()) {
            return null;
        }
        return userInput;
    }

    public static Integer intInput(String prompt) throws IOException {
        while (true) {
            out.print(prompt);
            out.flush();

            String userInput = in.readLine().trim();

            if (userInput.isEmpty()) {
                return null;
            }
            try {
                return Integer.parseInt(userInput);
            } catch (NumberFormatException e) {

            }
            out.println("Invalid input. Please enter a valid integer.");
        }

    }

    public static int notNullIntInput(String prompt) throws IOException {
        while (true) {
            out.print(prompt);
            out.flush();
            try {
                int userInput = Integer.parseInt(in.readLine().trim());
                return userInput;
            } catch (NumberFormatException e) {

            }
            out.println("Invalid input. Please enter a valid integer.");
        }
    }

    public static Double doubleInput(String prompt) throws IOException {
        while (true) {
            out.print(prompt);
            out.flush();
            String userInput = in.readLine().trim();
            try {
                double value = Double.parseDouble(userInput);
                if (Double.isFinite(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {

            }
            out.println("Invalid input. Please enter a valid double.");
        }
    }

    public static String dateInput(String prompt) throws IOException {
        while (true) {
            out.print(prompt);
            out.flush();
            String userInput = in.readLine().trim();
            String formattedDate = null;
            if (userInput.length() == 8) {
                formattedDate = userInput.substring(0, 4) + "-" + userInput.substring(4, 6) + "-"
                        + userInput.substring(6, 8);

                try {
                    LocalDate date = LocalDate.parse(formattedDate);
                    return userInput;
                } catch (DateTimeParseException e) {

                }
            }
            out.println("Invalid input. Please enter a valid date in the format YYYYMMDD.");
        }
    }
}
