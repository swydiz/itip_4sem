package org.example;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.Level;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);
    public static void main(String[] args) {
        Configurator.setRootLevel(Level.INFO);

        logger.info("Words to check: " + args.length);

        List<PalindromeResult> results = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            String str = args[i];
            boolean result = isPalindrome(str);
            System.out.println(str + " " + result);

            if (result) {
                logger.info("Word  '" + str + "' - palindrome");
            } else {
                logger.info("Word  '" + str + "' - not palindrome");
            }
            results.add(new PalindromeResult(str, result));
        }
        saveToJson(results);
    }

    public static void saveToJson(List<PalindromeResult> results) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            mapper.writeValue(new File("results.json"), results);

            logger.info("Results saved to results.json");
        } catch (Exception e) {
            logger.error("Error: " + e.getMessage());
        }
    }

    public static String reverseString(String str) {
        StringBuilder newString = new StringBuilder();
        for (int i = str.length() - 1; i >= 0 ; i--) {
            newString.append(str.charAt(i));
        }
        return newString.toString();
    }

    public static boolean isPalindrome(String str) {
        return reverseString(str).equals(str);
    }
}
