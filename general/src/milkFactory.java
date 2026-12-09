import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class milkFactory {
    static BufferedWriter bw;

    static {
        try {
            bw = new BufferedWriter(new FileWriter("factory.out"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("factory.in"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nFac = Integer.parseInt(st.nextToken());
        List<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < nFac; i++) { adj.add(new ArrayList<>()); }
        for(int i = 0; i < nFac -1; i++){
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            adj.get(to).add(from);
        }
    }
}
