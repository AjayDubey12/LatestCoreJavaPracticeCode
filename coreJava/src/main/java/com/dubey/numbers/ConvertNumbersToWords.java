package com.dubey.numbers;

public class ConvertNumbersToWords {
    private static final String[] units = {
            "", "One", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine", "Ten", "Eleven",
            "Twelve", "Thirteen", "Fourteen", "Fifteen",
            "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] tens = {
            "", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"
    };
    public static void main(String[] args) {
        int num=999999;
        System.out.println(" should be converted as  --> "+convertToIndianWords(1025));

        System.out.println(" Generic convertors to word upto 10 digit  --> "+convertToIndianWords(999999999L));

    }

    public static String convertToIndianWords(int number) {
        if (number == 0) return "Zero";

        if (number > 999999) return "Number out of range";

        StringBuilder result = new StringBuilder();

        int lakh = number / 100000;
        if (lakh > 0) {
            result.append(units[lakh]).append(" Lakh ");
            number %= 100000;
        }

        int thousand = number / 1000;
        if (thousand > 0) {
            if (thousand < 20)
                result.append(units[thousand]);
            else
                result.append(tens[thousand / 10]).append(" ").append(units[thousand % 10]);
            result.append(" Thousand ");
            number %= 1000;
        }

        int hundred = number / 100;
        if (hundred > 0) {
            result.append(units[hundred]).append(" Hundred ");
            number %= 100;
        }

        if (number > 0) {
            if (result.length() > 0) result.append("and ");
            if (number < 20)
                result.append(units[number]);
            else
                result.append(tens[number / 10]).append(" ").append(units[number % 10]);
        }

        return result.toString().trim().replaceAll("\\s+", " ");
    }

    public static String convertToIndianWords(long number) {
        if (number == 0) return "Zero";
        if (number > 9999999999L) return "Number out of supported range (max: 99,99,99,999)";

        StringBuilder result = new StringBuilder();

        // Crore
        int crore = (int) (number / 10000000);
        if (crore > 0) {
            result.append(numToWords(crore)).append(" Crore ");
            number %= 10000000;
        }

        // Lakh
        int lakh = (int) (number / 100000);
        if (lakh > 0) {
            result.append(numToWords(lakh)).append(" Lakh ");
            number %= 100000;
        }

        // Thousand
        int thousand = (int) (number / 1000);
        if (thousand > 0) {
            result.append(numToWords(thousand)).append(" Thousand ");
            number %= 1000;
        }

        // Hundred
        int hundred = (int) (number / 100);
        if (hundred > 0) {
            result.append(units[hundred]).append(" Hundred ");
            number %= 100;
        }

        // Remaining tens/units
        if (number > 0) {
            if (result.length() > 0) result.append("and ");
            result.append(numToWords((int) number));
        }

        return result.toString().trim().replaceAll("\\s+", " ");
    }

    private static String numToWords(int num) {
        if (num < 20) {
            return units[num];
        } else {
            return tens[num / 10] + (num % 10 != 0 ? " " + units[num % 10] : "");
        }
    }

}
