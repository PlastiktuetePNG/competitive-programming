import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.io.*;

public class FactoryMachines {
   static int[] kMachTime;
   static int tProd;
 public static void main(String[] args) throws IOException {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       StringTokenizer st = new StringTokenizer(br.readLine());
       int nMach = Integer.parseInt(st.nextToken());
       tProd = Integer.parseInt(st.nextToken());
       kMachTime = new int[nMach];
       st = new StringTokenizer(br.readLine());
       for (int i = 0; i < kMachTime.length; i++){
        kMachTime[i] = Integer.parseInt(st.nextToken());
       }
     System.out.println(binarySearch());
 }
    public static long binarySearch(){
     long hi = Long.MAX_VALUE;
     long lo = 0;
     long mid;
     while (hi > lo +1){
         mid = lo + (hi - lo)/2;
         if (prodInTime(mid) < tProd){
             lo = mid;
         } else{
             hi = mid;
         }
     }
     return hi;
    }
    public static long prodInTime(long mid){
     long prods = 0;
     for (int i = 0; i < kMachTime.length; i++){
         prods +=  (mid/kMachTime[i]);
         if (prods > tProd){
             break;
         }
     }
     return prods;
    }
}
