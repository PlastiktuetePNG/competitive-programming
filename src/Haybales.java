import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Haybales {
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nHay = Integer.parseInt(st.nextToken());
        int qQuery = Integer.parseInt(st.nextToken());
        int[] iLoca = new int[nHay];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < iLoca.length; i++) {
            iLoca[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(iLoca);
        for (int i = 0; i < qQuery; i++) {
            st = new StringTokenizer(br.readLine());
            int aBound = Integer.parseInt(st.nextToken());
            int bBound = Integer.parseInt(st.nextToken());
            System.out.println(getQueryHay(aBound, bBound, iLoca));
        }

    }

    public static int getQueryHay(int q1, int q2, int[] iLoca) {
        int resultQ1 = Arrays.binarySearch(iLoca, q1);
        if (resultQ1 < 0) {
            resultQ1 = Math.abs(resultQ1 +1) ;
        }
        int resultQ2 = Arrays.binarySearch(iLoca, q2) ;
        if (resultQ2 < 0) {
            resultQ2 = Math.abs(resultQ2 +2);
        }
            return resultQ2 - resultQ1 +1;
    }
}