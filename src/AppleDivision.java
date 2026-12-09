import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class AppleDivision {
  static int[] numbers;
  static List<Integer> listA = new ArrayList<>();
  static List<Integer> listB = new ArrayList<>();
  static long sumA = 0;
  static long sumB = 0;
  static long min = Long.MAX_VALUE;

  public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st = new StringTokenizer(br.readLine());
      numbers = new int[Integer.parseInt(st.nextToken())];
      st = new StringTokenizer(br.readLine());
      for(int i = 0; i < numbers.length; i++){
          numbers[i] = Integer.parseInt(st.nextToken());
      }
      subs(0);
      System.out.println(min);
  }

  public static void subs(int idx){
      if(idx >= numbers.length) {
          long tempDiff = Math.abs(sumA - sumB);
          min = Long.min(min, tempDiff);
          return;
      }
      listA.add(numbers[idx]);
      sumA += numbers[idx];
      subs(idx +1);
      sumA -= listA.get(listA.size() -1);
      listA.remove(listA.size() -1);
      listB.add(numbers[idx]);
      sumB += numbers[idx];
      subs(idx +1);
      sumB -= listB.get(listB.size() -1);
      listB.remove(listB.size() -1);
  }
}
