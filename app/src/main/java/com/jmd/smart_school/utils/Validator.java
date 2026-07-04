package com.jmd.smart_school.utils;

import java.time.LocalDate;
import java.util.UUID;

public class Validator {
    private static final String PHONE_REGEX = "^[0-9]{10}$";
    // 12-digit Aadhaar number
    private static final String AADHAAR_REGEX = "^[0-9]{12}$";

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches(PHONE_REGEX);
    }

    public static boolean isValidAadhaar(String aadhar) {
        return aadhar != null && aadhar.matches(AADHAAR_REGEX);
    }

    public static String generateRollNumber(String fullName) {
        // 1. Get the current year
        String year = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            year = String.valueOf(java.time.LocalDate.now().getYear());
        } else {
            // Fallback for older devices (API < 26)
            year = String.valueOf(java.util.Calendar.getInstance().get(java.util.Calendar.YEAR));
        }
        // 2. Extract first 3 letters of name (safely)
        String namePart = (fullName != null && fullName.length() >= 3)
                ? fullName.substring(0, 3).toUpperCase()
                : "STD";

        // 3. Generate a 4-character unique suffix
        String uniqueSuffix = UUID.randomUUID().toString().substring(0, 4).toUpperCase();

        // Result: 2026-SHI-A8F2
        return year + "-" + namePart + "-" + uniqueSuffix;
    }
}
