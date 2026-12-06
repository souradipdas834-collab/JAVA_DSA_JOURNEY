import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class PasswordGenerator {
    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 128;
    private static final String LOWERCASE = "abcdefghijkmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHJKLMNPQRSTUVWXYZ";
    private static final String DIGITS = "23456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.?";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Password Generator ===");
        System.out.println("Choose a length from " + MIN_LENGTH + " to " + MAX_LENGTH + ".");

        int length = readLength(input);
        List<String> selectedGroups = new ArrayList<>();

        if (readYesNo(input, "Include lowercase letters?")) {
            selectedGroups.add(LOWERCASE);
        }
        if (readYesNo(input, "Include uppercase letters?")) {
            selectedGroups.add(UPPERCASE);
        }
        if (readYesNo(input, "Include numbers?")) {
            selectedGroups.add(DIGITS);
        }
        if (readYesNo(input, "Include symbols?")) {
            selectedGroups.add(SYMBOLS);
        }

        if (selectedGroups.isEmpty()) {
            System.out.println("Choose at least one character group.");
            return;
        }

        System.out.println("\nYour password: " + generatePassword(length, selectedGroups));
    }

    private static int readLength(Scanner input) {
        while (true) {
            System.out.print("Password length: ");
            String value = input.nextLine().trim();
            try {
                int length = Integer.parseInt(value);
                if (length >= MIN_LENGTH && length <= MAX_LENGTH) {
                    return length;
                }
            } catch (NumberFormatException ignored) {
                // Show the same validation message for non-numeric and out-of-range input.
            }
            System.out.println("Enter a whole number between " + MIN_LENGTH + " and " + MAX_LENGTH + ".");
        }
    }

    private static boolean readYesNo(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/n]: ");
            String answer = input.nextLine().trim();
            if (answer.isEmpty() || answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("yes")) {
                return true;
            }
            if (answer.equalsIgnoreCase("n") || answer.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Enter Y or N.");
        }
    }

    private static String generatePassword(int length, List<String> groups) {
        if (length < groups.size()) {
            throw new IllegalArgumentException("Length must be at least the number of selected character groups.");
        }

        StringBuilder allCharacters = new StringBuilder();
        List<Character> password = new ArrayList<>(length);

        for (String group : groups) {
            allCharacters.append(group);
            password.add(group.charAt(RANDOM.nextInt(group.length())));
        }
        while (password.size() < length) {
            password.add(allCharacters.charAt(RANDOM.nextInt(allCharacters.length())));
        }

        Collections.shuffle(password, RANDOM);
        StringBuilder result = new StringBuilder(length);
        for (char character : password) {
            result.append(character);
        }
        return result.toString();
    }
}
