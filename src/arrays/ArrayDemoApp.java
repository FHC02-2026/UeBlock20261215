package arrays;

import java.util.Arrays;

public class ArrayDemoApp {

    // public static void main (String[] args)
    static void main() {

        String[] stringArray = {"Hello", "World", ", welcome", "to", "GDS"};

        System.out.println("stringArray = " + stringArray.length);
        System.out.println("stringArray[0] = " + stringArray[0]);

        System.out.println("original: " +  Arrays.toString(stringArray) );

        String[] result = reverseStringArray(stringArray);
        System.out.println("result: " +  Arrays.toString(result) );

        int[] arr = {5, 4, 3, 2, 1, 0, 5,06, 10, 1, 11, 2, 5, 22, 41, 1};
        System.out.println("average(arr) = " + average(arr));

        System.out.println("maxValue(arr) = " + maxValue(arr));
    }

    public static double average(int[] arr) {
        int sumOverAllElements = 0;

        for (int i = 0; i < arr.length; i++) {
            sumOverAllElements += arr[i];
        }

        return sumOverAllElements / (arr.length * 1.0);
    }

    public static int maxValue(int[] arr) {

        //int maxValue = Integer.MIN_VALUE;
        int maxValue = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (maxValue < arr[i]) {
                maxValue = arr[i];
            }
        }
        return maxValue;
    }


    public static String[] reverseStringArray(String[] array) {

        String[] helper = new String[array.length];

        for (int i = 0; i < array.length; i++) {
            helper[i] = array[array.length - i - 1];
            // i = 0; 5 - 0 - 1: 4
            // i = 1; 5 - 1 - 1: 3
            // i = 2; 5 - 2 - 1: 2
        }

        return helper;
    }
}
