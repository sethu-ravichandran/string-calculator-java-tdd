package co.incubyte.tdd;

public class StringCalculator {
    public int add(String inputNumber) {
        if (inputNumber.isEmpty()) return 0;

        return Integer.parseInt(inputNumber);
    }
}
