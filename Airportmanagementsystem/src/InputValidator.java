import java.util.regex.Pattern;

/**
 * Validates all user inputs for the airport system.
 * Provides clear error messages for each validation failure.
 */
public class InputValidator {

    // Passport: 1-2 letters followed by 6-9 digits (common international format)
    private static final Pattern PASSPORT_PATTERN = Pattern.compile("^[A-Z]{1,2}[0-9]{6,9}$");

    // Flight ID: 2 letters + 3-4 digits (e.g., AA123, EK1234)
    private static final Pattern FLIGHT_ID_PATTERN = Pattern.compile("^[A-Z]{2}[0-9]{3,4}$");

    // Seat number: 1-3 digits + A-F (e.g., 12A, 3B)
    private static final Pattern SEAT_PATTERN = Pattern.compile("^[0-9]{1,3}[A-F]$");

    // Phone: 7-15 digits, optional leading +
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{7,15}$");

    /** Check that a string is not null or blank */
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /** Validate and return trimmed non-empty string; throws if empty */
    public static String validateNotEmpty(String value, String fieldName) {
        if (!isNotEmpty(value)) {
            throw new IllegalArgumentException("ERROR: " + fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    /** Validate passport number format */
    public static String validatePassportNumber(String passport) {
        if (!isNotEmpty(passport)) {
            throw new IllegalArgumentException("ERROR: Passport number cannot be empty.");
        }
        String upper = passport.trim().toUpperCase();
        if (!PASSPORT_PATTERN.matcher(upper).matches()) {
            throw new IllegalArgumentException(
                "ERROR: Invalid passport number '" + passport + "'. "
                + "Expected format: 1-2 letters followed by 6-9 digits (e.g., AB123456).");
        }
        return upper;
    }

    /** Validate flight ID format */
    public static String validateFlightId(String flightId) {
        if (!isNotEmpty(flightId)) {
            throw new IllegalArgumentException("ERROR: Flight ID cannot be empty.");
        }
        String upper = flightId.trim().toUpperCase();
        if (!FLIGHT_ID_PATTERN.matcher(upper).matches()) {
            throw new IllegalArgumentException(
                "ERROR: Invalid flight ID '" + flightId + "'. "
                + "Expected format: 2 letters + 3-4 digits (e.g., AA123).");
        }
        return upper;
    }

    /** Validate seat number format */
    public static String validateSeatNumber(String seat) {
        if (!isNotEmpty(seat)) {
            throw new IllegalArgumentException("ERROR: Seat number cannot be empty.");
        }
        String upper = seat.trim().toUpperCase();
        if (!SEAT_PATTERN.matcher(upper).matches()) {
            throw new IllegalArgumentException(
                "ERROR: Invalid seat number '" + seat + "'. "
                + "Expected format: row number + letter A-F (e.g., 12A).");
        }
        return upper;
    }

    /** Validate phone number */
    public static String validatePhoneNumber(String phone) {
        if (!isNotEmpty(phone)) {
            throw new IllegalArgumentException("ERROR: Phone number cannot be empty.");
        }
        String trimmed = phone.trim();
        if (!PHONE_PATTERN.matcher(trimmed).matches()) {
            throw new IllegalArgumentException(
                "ERROR: Invalid phone number '" + phone + "'. "
                + "Expected 7-15 digits, optionally starting with +.");
        }
        return trimmed;
    }

    /** Validate that a numeric value is positive */
    public static double validatePositiveDouble(String value, String fieldName) {
        if (!isNotEmpty(value)) {
            throw new IllegalArgumentException("ERROR: " + fieldName + " cannot be empty.");
        }
        try {
            double d = Double.parseDouble(value.trim());
            if (d <= 0) {
                throw new IllegalArgumentException(
                    "ERROR: " + fieldName + " must be a positive number. Got: " + value);
            }
            return d;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "ERROR: " + fieldName + " must be a valid number. Got: '" + value + "'.");
        }
    }

    /** Validate a positive integer */
    public static int validatePositiveInt(String value, String fieldName) {
        if (!isNotEmpty(value)) {
            throw new IllegalArgumentException("ERROR: " + fieldName + " cannot be empty.");
        }
        try {
            int i = Integer.parseInt(value.trim());
            if (i <= 0) {
                throw new IllegalArgumentException(
                    "ERROR: " + fieldName + " must be a positive integer. Got: " + value);
            }
            return i;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "ERROR: " + fieldName + " must be a valid integer. Got: '" + value + "'.");
        }
    }

    /** Validate class type selection */
    public static String validateClassType(String classType) {
        if (!isNotEmpty(classType)) {
            throw new IllegalArgumentException("ERROR: Class type cannot be empty.");
        }
        String upper = classType.trim().toUpperCase();
        if (!upper.equals("ECONOMY") && !upper.equals("BUSINESS") && !upper.equals("FIRST")) {
            throw new IllegalArgumentException(
                "ERROR: Invalid class type '" + classType + "'. "
                + "Valid options: Economy, Business, First.");
        }
        return upper;
    }

    /** Validate payment method */
    public static String validatePaymentMethod(String method) {
        if (!isNotEmpty(method)) {
            throw new IllegalArgumentException("ERROR: Payment method cannot be empty.");
        }
        String upper = method.trim().toUpperCase();
        if (!upper.equals("CASH") && !upper.equals("CARD") && !upper.equals("ONLINE")) {
            throw new IllegalArgumentException(
                "ERROR: Invalid payment method '" + method + "'. "
                + "Valid options: Cash, Card, Online.");
        }
        return upper;
    }
}
