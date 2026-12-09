import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class SubarraySum {
        static int[] testArray;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int targetSum = Integer.parseInt(st.nextToken());
        testArray = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            testArray[i] = Integer.parseInt(st.nextToken());
        }
        System.out.println(getSubarray(targetSum));
    }


    public static int getSubarray(int x) {
            int leftPointer = 0;
            int rightPointer = 0;
            int counter = 0;
            int sum = 0;
            while(leftPointer < testArray.length) {
               while(sum < x && rightPointer < testArray.length) {
                   sum += testArray[rightPointer];
                   rightPointer++;
               }
               if (sum == x) {
                   counter++;
               }
               sum -= testArray[leftPointer];
               leftPointer++;
            }
            return counter;
    }
}
