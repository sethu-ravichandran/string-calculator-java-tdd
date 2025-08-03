package co.incubyte.tdd;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class StringCalculatorTest {
    static int five;

    @BeforeAll
    public static void beforeAll() {
        five = 5;
    }

    @Nested
    class RequirementOneTest {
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

            int sumWhenTheInputIsFive = stringCalculator.add("5");

            assertThat(sumWhenTheInputIsFive, is(equalTo(five)));
        }

        @Test
        public void toReturnTheSumWhenTheInputsAreTwoNumbers() {
            StringCalculator stringCalculator = new StringCalculator();

            int sumOfTwoAndThree = stringCalculator.add("2,3");

            assertThat(sumOfTwoAndThree, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementTwoTest {
        @Test
        public void toReturnTheSumWhenTheInputsAreMultipleNumbers(){
            StringCalculator stringCalculator = new StringCalculator();

            int sumOfOneTwoAndTwo = stringCalculator.add("1,2,2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementThreeTest {
        @Test
        public void toReturnTheSumWhenTheInputsContainNewLineDelimiter() {
            StringCalculator stringCalculator = new StringCalculator();

            int sumOfOneTwoAndTwo = stringCalculator.add("1,2\n2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }
}
