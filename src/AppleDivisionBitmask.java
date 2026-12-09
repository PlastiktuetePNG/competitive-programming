import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class AppleDivisionBitmask {
        static int[] numbers;

        static long min = Long.MAX_VALUE;

        public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            StringTokenizer st = new StringTokenizer(br.readLine());
            numbers = new int[Integer.parseInt(st.nextToken())];
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i < numbers.length; i++){
                numbers[i] = Integer.parseInt(st.nextToken());
            }
            for(long mask = 0; mask < (1 << numbers.length); mask++){
                 long sumA = 0;
                long sumB = 0;
               for(int i = 0; i < numbers.length; i++){
                   if((mask & (1 << i)) > 0){
                       sumA += numbers[i];
                   } else{
                       sumB += numbers[i];
                   }
               }
               min = Long.min(min, Math.abs(sumA - sumB));
            }
            System.out.println(min);
        }


    }
