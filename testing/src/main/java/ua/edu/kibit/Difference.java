package ua.edu.kibit;

public class Difference {

    private static final int MIN = 1;
    private static final int MAX = 100000;

    public int subtractProductAndSum(int number) {
        if (number < MIN || number > MAX) {
            return -1;
        }

        int product = 1;
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            product *= digit;
            sum += digit;
            number /= 10;
        }

        return product - sum;
    }
}