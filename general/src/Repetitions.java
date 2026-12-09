import java.util.Scanner;

public class Repetitions {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        int max = Integer.MIN_VALUE;
        String[] arrayA = input.split("[CGT]+");
        String[] arrayC = input.split("[AGT]+");
        String[] arrayG = input.split("[CAT]+");
        String[] arrayT = input.split("[CGA]+");
        max = findMax(arrayA, max);
        max = findMax(arrayC, max);
        max = findMax(arrayG, max);
        max = findMax(arrayT, max);
        System.out.println(max);
    }
    public static int findMax(String[] stringArray, int max) {
        for (String currentString : stringArray) {
            if (currentString != null) {
                if (currentString.length() > max) {
                    max = currentString.length();
                }
            }
        }
        return max;
    }
}
