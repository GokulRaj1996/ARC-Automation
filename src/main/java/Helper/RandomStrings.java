package Helper;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RandomStrings {

    public static String GeneratingRandomStringBounded(int length) {

        int Length = length;
        boolean useLetters = true;
        boolean useNumbers = true;
        String generatedString = RandomStringUtils.random(Length, useLetters, useNumbers);
        return generatedString;
    }

//    public static String GeneratingRandomNumbers(int length) {
//
//        int Length = length;
//        boolean useLetters = false;
//        boolean useNumbers = true;
//        String generatedString = RandomStringUtils.random(Length, useLetters, useNumbers);
//        return generatedString;
//    }
    public static String GeneratingRandomNumbers(int length) {

        if (length > 10) throw new IllegalArgumentException("Max 10 unique digits (0–9)");

        List<Character> digits = new ArrayList<>();
        for (char ch = '0'; ch <= '9'; ch++) {
            digits.add(ch);
        }

        Collections.shuffle(digits);
        StringBuilder result = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            result.append(digits.get(i));
        }

        return result.toString();
    }





}
