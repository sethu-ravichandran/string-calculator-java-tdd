package co.incubyte.tdd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String inputNumbers) {
        int sumOfNumbers = 0;
        List<Integer> negativeNumbers = new ArrayList<>();

        if (inputNumbers.isEmpty()) return 0;

        List<String> delimiters = new ArrayList<>(Arrays.asList(",","\n"));

        if(inputNumbers.startsWith("//"))
        {
            int newLineIndex = inputNumbers.indexOf("\n");
            String delimiterSubString = inputNumbers.substring(2, newLineIndex);

            if(delimiterSubString.startsWith("[")){
                Matcher matcher = Pattern.compile("\\[(.*?)]").matcher(delimiterSubString);

                while (matcher.find())
                {
                    delimiters.add(Pattern.quote(matcher.group(1)));
                }
            } else {
                delimiters.add(Pattern.quote(delimiterSubString));
            }

            inputNumbers = inputNumbers.substring(newLineIndex + 1);
        }

        String regEx = String.join("|", delimiters);
        String[] digits = inputNumbers.split(regEx);
        for (String digit : digits)
        {
            int number = Integer.parseInt(digit);

            if (number < 0) negativeNumbers.add(number);

            if (number <= 1000) sumOfNumbers += number;
        }

        if (!negativeNumbers.isEmpty())
        {
            throw new IllegalArgumentException("Input should not contain a negative number : " + negativeNumbers);
        }

        return sumOfNumbers;
    }
}
