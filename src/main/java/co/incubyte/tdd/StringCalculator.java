package co.incubyte.tdd;

public class StringCalculator {
    public int add(String inputNumbers) {
        int sumOfNumbers = 0;

        if (inputNumbers.isEmpty()) return 0;

        String[] digits = inputNumbers.split(",|\n");
        for (String digit : digits)
        {
            sumOfNumbers += Integer.parseInt(digit);
        }

        return sumOfNumbers;
    }
}
