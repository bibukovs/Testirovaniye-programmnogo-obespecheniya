package ua.edu.kibit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class DifferenceTest {

    private Difference difference;

    @BeforeEach
    void setUp() {
        difference = new Difference();
    }

    @ParameterizedTest(name = "when number is {0} then result is {1}")
    @CsvFileSource(resources = "/out_of_range.csv", numLinesToSkip = 1)
    void shouldReturnMinusOneWhenNumberOutOfRange(int number, int expected) {
        Assertions.assertEquals(expected, difference.subtractProductAndSum(number));
    }

    @ParameterizedTest(name = "when number is {0} then result is {1}")
    @CsvFileSource(resources = "/number_1.csv", numLinesToSkip = 1)
    void shouldReturnZeroWhenNumberIsOne(int number, int expected) {
        Assertions.assertEquals(expected, difference.subtractProductAndSum(number));
    }

    @ParameterizedTest(name = "when number is {0} then result is {1}")
    @CsvFileSource(resources = "/number_234.csv", numLinesToSkip = 1)
    void shouldReturnFifteenWhenNumberIs234(int number, int expected) {
        Assertions.assertEquals(expected, difference.subtractProductAndSum(number));
    }

    @ParameterizedTest(name = "when number is {0} then result is {1}")
    @CsvFileSource(resources = "/number_4421.csv", numLinesToSkip = 1)
    void shouldReturnTwentyOneWhenNumberIs4421(int number, int expected) {
        Assertions.assertEquals(expected, difference.subtractProductAndSum(number));
    }
}