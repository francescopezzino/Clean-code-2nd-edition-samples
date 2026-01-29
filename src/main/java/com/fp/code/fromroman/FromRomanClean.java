package com.fp.code.fromroman;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FromRomanClean {
    private String roman;
    List<Integer> numbers = new ArrayList<>();
    Map<Character, Integer> values = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000);

    public FromRomanClean(String roman) {
        this.roman = roman;
    }

    public static int convert(String roman) {
        return new FromRomanClean(roman).doConversion();
    }

    private int doConversion() {
        checkForIllegalPrefixCombinations();
        checkForImproperRepetitions();
        convertToNumbers();
        checkNumbersAreInOrder();
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    private void checkForIllegalPrefixCombinations() {
        if (roman.contains("VIV") ||
                roman.contains("IVI") ||
                roman.contains("IXI") ||
                roman.contains("LXL") ||
                roman.contains("XLX") ||
                roman.contains("XCX") ||
                roman.contains("DCD") ||
                roman.contains("CDC") ||
                roman.contains("MCM")) {
            throw new InvalidRomanNumeralException(roman);
        }
    }

    private void checkForImproperRepetitions() {
        for (String badRep : new String[]
                {"IIII", "VV", "XXXX", "LL",
                        "CCCC", "DD", "MMMM"}) {
            if (roman.contains(badRep)) {
                throw new InvalidRomanNumeralException(roman);
            }
        }
    }

    private void convertToNumbers() {
        char[] chars = roman.toCharArray();
        int l = chars.length;
        for (int i = 0; i < l; i++) {
            char nextChar = i + 1 < l ? chars[i + 1] : 0;
            int nextValue = values.get(nextChar);
            switch (chars[i]) {
                case 'I' -> {
                    if (nextChar == 'V' || nextChar == 'X') {
                        numbers.add(nextValue - 1);
                        i++;
                    } else numbers.add(1);
                }
                case 'V' -> numbers.add(5);
                case 'X' -> {
                    if (nextChar == 'L' || nextChar == 'C') {
                        numbers.add(nextValue - 10);
                        i++;
                    } else numbers.add(10);
                }
                case 'L' -> numbers.add(50);
                case 'C' -> {
                    if (nextChar == 'D' || nextChar == 'M') {
                        numbers.add(nextValue - 100);
                        i++;
                    } else numbers.add(100);
                }
                case 'D' -> numbers.add(500);
                case 'M' -> numbers.add(100);
                default -> throw new InvalidRomanNumeralException(roman);
            }
        }
    }

    private void checkNumbersAreInOrder() {
        int lastDigit = 1000;
        for (int number : numbers) {
            if (number > lastDigit) {
                throw new InvalidRomanNumeralException(roman);
            }
            lastDigit = number;
        }
    }

    public static
    class InvalidRomanNumeralException extends RuntimeException {
        public InvalidRomanNumeralException(String roman) {
            super("Invalid Roman numeral: " + roman);
        }
    }
}
