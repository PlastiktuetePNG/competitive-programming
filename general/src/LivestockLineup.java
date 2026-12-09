import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class LivestockLineup {
    static String[] xyCow = {"Beatrice", "Belinda", "Bella","Bessie", "Betsy","Blue","Buttercup","Sue"};
    static List<String> perm = new ArrayList<>();
    static boolean[] chosen = new boolean[xyCow.length];
    static String[][] cond;
    static boolean solFound = false;
    static BufferedWriter bw;

    static {
        try {
            bw = new BufferedWriter(new FileWriter("lineup.out"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("lineup.in"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nCond = Integer.parseInt(st.nextToken());
        cond = new String[nCond][];
        for(int i = 0; i < cond.length; i++){
            String line = br.readLine();
            cond[i] = line.split(" must be milked beside ");
        }
        search();
        bw.close();
    }
    public static void search() throws IOException {
        if(solFound){
            return;
        }
        if(perm.size() == xyCow.length){
            int condC = 0;
            for(int i = 0; i < cond.length; i++){
                for(int j = 0; j < xyCow.length;j++){
                    if (cond[i][0].equals(perm.get(j))){
                        if(j -1 >= 0){
                            if(perm.get(j -1).equals(cond[i][1])){
                                condC++;
                            }
                        }
                        if (j +1 < xyCow.length){
                            if(perm.get(j +1).equals(cond[i][1])){
                                condC++;
                            }
                        }



                    }
                }
            }
            if (condC == cond.length){
                for(int i = 0; i < perm.size(); i++){
                    bw.write(perm.get(i));
                    if(i != perm.size() -1) {
                        bw.newLine();
                    }
                }
                solFound = true;
            }
            return;
        }
        for(int i = 0; i < xyCow.length; i++){
            if(chosen[i]){
                continue;
            }
            chosen[i] = true;
            perm.add(xyCow[i]);
            search();
            chosen[i] = false;
            perm.remove(perm.size() -1);
        }
    }
}
