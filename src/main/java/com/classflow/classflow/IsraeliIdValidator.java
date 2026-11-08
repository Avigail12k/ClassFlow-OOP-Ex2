
package com.classflow.classflow;

public class IsraeliIdValidator {

    public static boolean isValid(String id) {

        // An Israeli ID must contain exactly 9 digits
        if (id == null || !id.matches("\\d{9}")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 9; i++) {

            int digit = Character.getNumericValue(id.charAt(i));

            int multiplier = (i % 2 == 0) ? 1 : 2;

            int result = digit * multiplier;

            if (result > 9) {
                result -= 9;
            }

            sum += result;
        }

        return sum % 10 == 0;
    }
}
