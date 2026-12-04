package internship;

import java.util.Scanner;

/**
 * Reads the search criteria from the console and builds a requestQuery,
 * so the search no longer has to be hard-coded in main().
 */
public class QueryInputHandler {
    private final Scanner scanner;

    public QueryInputHandler() {
        this(new Scanner(System.in));
    }

    public QueryInputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Asks the user for each field and returns a ready-to-use query. */
    public requestQuery readQuery() {
        System.out.println("=== Internship Search ===");
        System.out.println("(press Enter to skip any question)");

        String title = ask("Job title (e.g. software engineer): ");
        String role = ask("Role / keyword (e.g. backend): ");
        String country = ask("Country code (e.g. US): ");
        String duration = askDuration("Duration in months (e.g. 3): ");

        // is_remote, season, custom and the unused 6th argument are not sent
        // by openintern.getapiurlform() yet, so we pass neutral values here.
        return new openintern(title, country, false, "", "", "", role, duration);
    }

    /** Prints a prompt and returns the trimmed answer ("" if the user skipped it). */
    private String ask(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    /** Keeps asking until the answer is empty or a positive whole number. */
    private String askDuration(String prompt) {
        while (true) {
            String answer = ask(prompt);
            if (answer.isEmpty() || isPositiveInteger(answer)) {
                return answer;
            }
            System.out.println("Please enter a positive whole number, or press Enter to skip.");
        }
    }

    private boolean isPositiveInteger(String text) {
        try {
            return Integer.parseInt(text) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
