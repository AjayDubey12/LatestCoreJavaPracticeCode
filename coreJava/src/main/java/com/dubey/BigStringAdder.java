package com.dubey;

public class BigStringAdder {

    // Removes commas from the input
    private static String stripCommas(String s) {
        return s.replace(",", "").trim();
    }

    // Adds commas every three digits from right to left
    private static String formatWithCommas(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ',');
        }
        return sb.toString();
    }

    // Adds two numbers with comma support
    public static String addWithCommas(String a, String b) {
        String num1 = stripCommas(a);
        String num2 = stripCommas(b);
        String sum = add(num1, num2);
        return formatWithCommas(sum);
    }

    // Core digit-by-digit addition
    public static String add(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {
            int digit1 = (i >= 0) ? num1.charAt(i--) - '0' : 0;
            int digit2 = (j >= 0) ? num2.charAt(j--) - '0' : 0;
            int sum = digit1 + digit2 + carry;

            result.append(sum % 10);
            carry = sum / 10;
        }

        return result.reverse().toString();
    }

    // --- Demo ---
    public static void main(String[] args) {
        // Simple test without commas
        System.out.println(add("999", "1")); // 1000

        // Input with commas, output formatted with commas
        System.out.println(addWithCommas("1,200", "1,500")); 
        // Output: 2,700

        // Very large input (100+ digits)
        String big1 = "9".repeat(120); // 120-digit number of all 9s
        String big2 = "1";
        System.out.println(addWithCommas(big1, big2));
        // Output: 1 followed by 120 zeros (with commas inserted)
    }
}
