package co.incubyte.tdd;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String inputNumbers) {
        int sumOfNumbers = 0;
        List<Integer> negativeNumbers = new ArrayList<>();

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
