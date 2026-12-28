
import java.util.Arrays;

class RandomNumberStatistics {

    public int[] generate4DigitRandomArray(int size) {

        int[] numbers = new int[size];

        int minimumValue = 1000;
        int range = 9000;

        for (int i = 0; i < size; i++) {

            numbers[i] = (int) (Math.random() * range) + minimumValue;
        }

        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {

        double sum = 0;

        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            sum = sum + numbers[i];

            minimum = (int) Math.min(minimum, numbers[i]);

            maximum = (int) Math.max(maximum, numbers[i]);
        }

        double average = sum / numbers.length;

        double[] result = {average, minimum, maximum};

        return result;
    }

    public static void main(String[] args) {

        int size = 5;

        RandomNumberStatistics calculator = new RandomNumberStatistics();

        int[] numbers = calculator.generate4DigitRandomArray(size);

        double[] result = calculator.findAverageMinMax(numbers);

        System.out.println("Generated Random Numbers: " + Arrays.toString(numbers));

        System.out.println("Average: " + result[0]);

        System.out.println("Minimum: " + result[1]);

        System.out.println("Maximum: " + result[2]);
    }
}
