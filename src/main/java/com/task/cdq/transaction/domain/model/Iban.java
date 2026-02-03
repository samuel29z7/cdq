package com.task.cdq.transaction.domain.model;

import java.math.BigInteger;

/**
 * Value object representing an IBAN.
 * Performs validation of format and checksum (Modulo 97) upon creation.
 */
public record Iban(String value) {

    public Iban {
        if (!isValid(value)) {
            throw new IllegalArgumentException("Invalid IBAN format or checksum");
        }
    }

    /**
     * Statistically validates if a string is a valid IBAN.
     * 
     * @param value the string to validate
     * @return true if valid
     */
    public static boolean isValid(String value) {
        if (value == null || value.isBlank()) return false;
        String cleaned = value.replaceAll("\\s+", "").toUpperCase();
        if (cleaned.length() < 15 || cleaned.length() > 34) return false;

        String rearranged = cleaned.substring(4) + cleaned.substring(0, 4);
        StringBuilder sb = new StringBuilder();
        for (char c : rearranged.toCharArray()) {
            if (Character.isDigit(c)) {
                sb.append(c);
            } else if (Character.isLetter(c)) {
                sb.append(Character.getNumericValue(c));
            } else {
                return false;
            }
        }

        try {
            return new BigInteger(sb.toString()).mod(BigInteger.valueOf(97)).intValue() == 1;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
