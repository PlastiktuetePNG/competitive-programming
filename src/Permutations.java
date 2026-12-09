import java.util.ArrayList;
import java.util.List;

public class Permutations {
    static int[] numbers = {};
    static List<Integer> perms = new ArrayList<>();
    static boolean[] chosen = new boolean[numbers.length];
   public static void main(String[] args) {
        perm(perms);
    }

    public static void perm(List<Integer> curr){
        for(int i = 0; i < numbers.length; i++){
            if(curr.size() == numbers.length){
                System.out.println(curr);
                return;
            }
            if(chosen[i]){
                continue;
            }
            chosen[i] = true;
            curr.add(numbers[i]);
            perm(curr);
            curr.removeLast();
            chosen[i] = false;
        }
    }
}
