import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.*;

// BINARY SEARCH EXAMPLE
public class FactoryMachines {
    static long timeUpper = Long.MAX_VALUE;
    static long timeLower = 0;
    static long middle;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int[] machineTime = new int[n];
        for (int i = 0; i < n; i++) {
            machineTime[i] = Integer.parseInt(st.nextToken());
        }
        long products = 0;
        long temp = 0;
        while(timeUpper > timeLower){
            middle = timeLower + (timeUpper - timeLower) / 2;
            products = 0;
            for (int i = 0; i < machineTime.length; i++){
                temp = middle % machineTime[i];
                products += (middle - temp) / machineTime[i];
                if(products > t){
                    break;
                }
            }
            if (products < t){
                timeLower = middle +1;
            }
            if (products > t){
                timeUpper = middle -1;
            }
            if (products == t){
                break;
            }
        }
        System.out.println(middle);

    }

}
