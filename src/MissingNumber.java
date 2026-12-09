import java.util.*;
public class MissingNumber {
    static List<Integer> numbers = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = Integer.parseInt(scanner.nextLine());
        String[] numbers = scanner.nextLine().split(" ");
        int[] num = new int[input -1];
        for (int i = 0; i < numbers.length; i++) {
            num[i] = Integer.parseInt(numbers[i]);
        }
        int holder = num[0];
        Arrays.sort(num);
        if (num[0] != 1) {
            System.out.println(1);
        } else if (num[input -2] != input) {
            System.out.println(input);
        }
        for (int currentInt : num) {
            if (currentInt == holder +2) {
                System.out.println(currentInt -1);
                break;
            }
            holder = currentInt;
        }
    }
}
