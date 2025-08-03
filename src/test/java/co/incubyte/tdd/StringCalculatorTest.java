package co.incubyte.tdd;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StringCalculatorTest {
    static int five;
    static StringCalculator stringCalculator;

    @BeforeAll
    public static void beforeAll() {
        five = 5;
        stringCalculator = new StringCalculator();
    }

    @Nested
    class RequirementOneTest {
        @Test
        public void toReturnZeroAsSumWhenTheInputContainsAnEmptyString() {

            int zero = 0;

            int sumWhenTheInputIsAnEmptyString = stringCalculator.add("");

            assertThat(sumWhenTheInputIsAnEmptyString, is(equalTo(zero)));
        }

        @Test
        public void toReturnTheNumberItselfAsSumWhenTheInputContainsASingleNumber() {

            int sumWhenTheInputIsFive = stringCalculator.add("5");

            assertThat(sumWhenTheInputIsFive, is(equalTo(five)));
        }

        @Test
        public void toReturnTheSumWhenTheInputContainsTwoNumbers() {

            int sumOfTwoAndThree = stringCalculator.add("2,3");

            assertThat(sumOfTwoAndThree, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementTwoTest {
        @Test
        public void toReturnTheSumWhenTheInputContainsMultipleNumbers(){

            int sumOfOneTwoAndTwo = stringCalculator.add("1,2,2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementThreeTest {
        @Test
        public void toReturnTheSumWhenTheInputContainsNewLineDelimiter() {

            int sumOfOneTwoAndTwo = stringCalculator.add("1,2\n2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementFourTest {
        @Test
        public void toReturnTheSumWhenTheInputContainsCustomDelimiter() {

            int sumOfOneTwoAndTwo = stringCalculator.add("//;\n1;2;2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementFiveTest {
        @Test
        public void toThrowExceptionWhenTheInputContainsNegativeNumbers(){
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                stringCalculator.add("1,-2,-2");
            });

            assertTrue(exception.getMessage().contains("-2"));
        }
    }

    @Nested
    class RequirementSixTest {
        @Test
        public void toIgnoreTheNumbersWhichAreGreaterThanThousand(){
            int sumOfFiveAndThousandTwo = stringCalculator.add("5,1002");

            assertThat(sumOfFiveAndThousandTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementSevenTest {
        @Test
        public void toReturnTheSumWhenTheInputContainsCustomDelimiterOfCustomLength(){
            int sumOfOneTwoAndTwo = stringCalculator.add("//[***]\n1***2***2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementEightTest {
        @Test
        public void toReturnTheSumWhenTheInputContainsMultipleCustomDelimiters(){
            int sumOfOneTwoAndTwo = stringCalculator.add("//[*][%]\n1*2%2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }

    @Nested
    class RequirementNineTest {
        @Test
        public void toReturnTheSumWhenTheInputContainsMultipleCustomDelimitersOfCustomLength(){
            int sumOfOneTwoAndTwo = stringCalculator.add("//[**][%%]\n1**2%%2");

            assertThat(sumOfOneTwoAndTwo, is(equalTo(five)));
        }
    }
}
