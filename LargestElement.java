public class LargestElement {
    public static void main(String[] args) {
        int[] numbers = {20, 10, 20, 4, 100};

        // Assume the first element is the largest
        int max = numbers[0];

        // Loop through the rest of the array to find any larger value
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Largest element: " + max);
    }
}