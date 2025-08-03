package co.incubyte.tdd;

import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String inputNumbers) {
        int sumOfNumbers = 0;

        if (inputNumbers.isEmpty()) return 0;

        String delimiter = "[,\n]";

        if(inputNumbers.startsWith("//"))
        {
            delimiter = Pattern.quote(inputNumbers.substring(2,3));
            inputNumbers = inputNumbers.substring(4);
        }

        String[] digits = inputNumbers.split(delimiter);
        for (String digit : digits)
        {
            sumOfNumbers += Integer.parseInt(digit);
        }

        return sumOfNumbers;
    }
}
