package co.incubyte.tdd;

import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class StringCalculatorTest {

    //requirement-1
    @Test
    public void toReturnZeroAsSumWhenTheInputIsAnEmptyString() {

        StringCalculator stringCalculator = new StringCalculator();
        int zero = 0;

        int sumWhenTheInputIsAnEmptyString = stringCalculator.add("");

        assertThat(sumWhenTheInputIsAnEmptyString, is(equalTo(zero)));
    }

    @Test
    public void toReturnTheNumberItselfAsSumWhenTheInputIsASingleNumber() {

        StringCalculator stringCalculator = new StringCalculator();
        int five = 5;

        int sumWhenTheInputIsFive = stringCalculator.add("5");

        assertThat(sumWhenTheInputIsFive, is(equalTo(five)));
    }

    @Test
    public void toReturnTheSumWhenTheInputsAreTwoNumbers() {
        StringCalculator stringCalculator = new StringCalculator();
        int five = 5;

        int sumOfTwoAndThree = stringCalculator.add("2,3");

        assertThat(sumOfTwoAndThree, is(equalTo(five)));
    }
}
