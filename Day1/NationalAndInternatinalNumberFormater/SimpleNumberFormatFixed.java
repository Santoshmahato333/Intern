package Day1.NationalAndInternatinalNumberFormater;
import java.util.Scanner;

public class SimpleNumberFormatFixed {
    
    // US format: groups of 3 digits
    public static String formatUS(String number) {
        //Split into integer and decimal parts

        String[] parts = number.split("\\.");
        String intPart = parts[0];
        String decPart = parts.length > 1 ? "." + parts[1] : "";
        
        StringBuilder result = new StringBuilder();
        int count = 0;
        //Loop from right to left
        for (int i = intPart.length() - 1; i >= 0; i--) {
            if (count > 0 && count % 3 == 0) {
                result.insert(0, ",");//Insert comma every 3 digits
            }
            result.insert(0, intPart.charAt(i));
            count++;
        }
        
        return result + decPart;
    }
    
    // Nepali format: first group of 3, then groups of 2
    public static String formatNepali(String number) {
        String[] parts = number.split("\\.");
        String intPart = parts[0];
        String decPart = parts.length > 1 ? "." + parts[1] : "";
        
        StringBuilder result = new StringBuilder();
        int count = 0;
        //Loop from right to left
        for (int i = intPart.length() - 1; i >= 0; i--) {
            if (count > 0) {
                // Insert comma after the first 3 digits, then every 2 digits
                if (count == 3 || (count > 3 && (count - 3) % 2 == 0)) {
                    result.insert(0, ",");
                }
            }
            result.insert(0, intPart.charAt(i));
            count++;
        }
        
        return result + decPart;
    }

    // --- Nepali/Indian Style Words (Lakh/Crore) ---
    private static final String[] UNITS = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
        "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] TENS = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    public static String numberToWordsIndian(long n) {
        if (n == 0) return "Zero";
        return convertNepali(n).trim();
    }

    private static String convertNepali(long n) {
        if (n < 20) return UNITS[(int) n];
        if (n < 100) return TENS[(int) n / 10] + " " + UNITS[(int) n % 10];
        if (n < 1000) return UNITS[(int) n / 100] + " Hundred " + convertNepali(n % 100);
        if (n < 100000) return convertNepali(n / 1000) + " Thousand " + convertNepali(n % 1000);
        if (n < 10000000) return convertNepali(n / 100000) + " Lakh " + convertNepali(n % 100000);
        return convertNepali(n / 10000000) + " Crore " + convertNepali(n % 10000000);
    }

    // --- International Style Words (Million/Billion) ---
    public static String numberToWordsInternational(long n) {
        if (n == 0) return "Zero";
        return convertInternational(n).trim();
    }

    private static String convertInternational(long n) {
        if (n < 20) return UNITS[(int) n];
        if (n < 100) return TENS[(int) n / 10] + " " + UNITS[(int) n % 10];
        if (n < 1000) return UNITS[(int) n / 100] + " Hundred " + convertInternational(n % 100);
        if (n < 1000000) return convertInternational(n / 1000) + " Thousand " + convertInternational(n % 1000);
        if (n < 1000000000) return convertInternational(n / 1000000) + " Million " + convertInternational(n % 1000000);
        return convertInternational(n / 1000000000) + " Billion " + convertInternational(n % 1000000000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        String input = sc.next().replaceAll(",", "");
        sc.close();
        

        long intPart = 0;
        try {
            intPart = Long.parseLong(input.split("\\.")[0]);
        } catch (Exception e) {
            System.out.println("Number too big for words.");
        }
        System.out.println("International Format: " + formatUS(input));
        System.out.println("In Words: " + numberToWordsInternational(intPart));
        System.out.println("\t");
        System.out.println("Nepali Format: " + formatNepali(input));
        System.out.println("In Words: " + numberToWordsIndian(intPart));

    }
}
