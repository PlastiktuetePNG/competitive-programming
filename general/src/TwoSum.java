import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
    static int[] testArray = {1, 2, 5, 7};
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Arrays.sort(testArray);
        int targetSum = 8;
        System.out.println(Arrays.toString(testArray));
        System.out.println(getTwoSumIndex(targetSum));
    }

    public static String getTwoSumIndex(int x) {
        int leftPointer = 0;
        int rightPointer = testArray.length -  1;
        while (testArray[leftPointer] + testArray[rightPointer] != x) {
            if(testArray[leftPointer] + testArray[rightPointer] > x) {
                rightPointer--;
                if (rightPointer < 0){
                    return "no valid TwoSum";
                }
            }
            if (testArray[leftPointer] + testArray[rightPointer] < x) {
                leftPointer++;
            }
            if (leftPointer >= testArray.length){
                return "no valid TwoSum";
            }
        }
        return "" + leftPointer + " and " + rightPointer;
    }
}
