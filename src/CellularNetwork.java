import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CellularNetwork
{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] nCity = new int[Integer.parseInt(st.nextToken())];
        int[] mCell = new int[Integer.parseInt(st.nextToken())];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < nCity.length; i++){
            nCity[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < mCell.length; i++){
            mCell[i] = Integer.parseInt(st.nextToken());
        }
        int max = 0;
        for(int i = 0; i < nCity.length; i++){
            int temp = binarySearchForMinRange(nCity[i], mCell);
            max = Math.max(temp, max);
        }
        System.out.println(max);
    }
    private static int binarySearchForMinRange(int nCity, int[] mCell) {
        int mCellIdx = Arrays.binarySearch(mCell, nCity);
        if (mCellIdx >= 0) {
            return 0;
        } else {
            int min = Math.abs(mCellIdx + 2);
            int max = Math.abs(mCellIdx + 1);
            if(max >= mCell.length){
                return Math.abs(nCity - mCell[min]);
            }
            if(min == 1){
                return Math.abs(nCity - mCell[max]);
            }
            if(Math.abs(nCity - mCell[max]) < Math.abs(nCity - mCell[min])){
                return(Math.abs(nCity - mCell[max]));
            } else{
                return Math.abs(nCity - mCell[min]);
            }

        }

    }
}
