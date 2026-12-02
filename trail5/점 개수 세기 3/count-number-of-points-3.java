import java.util.*;
import java.io.*;

public class Main {
    private static int n, q;
    private static int[] points;
    private static int[][] queries;
    private static Map<Integer, Integer> hm = new HashMap<>();

    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        n = Integer.parseInt(st.nextToken());
        q = Integer.parseInt(st.nextToken());
        
        points = new int[n];
        st = new StringTokenizer(bf.readLine());
        for(int i=0;i<n;i++) {
            points[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(points);
        for(int i=0;i<n;i++) {
            hm.put(points[i], i);
        }

        queries = new int[q][2];
        for (int i = 0; i < q; i++) {
            st = new StringTokenizer(bf.readLine());
            queries[i][0] = Integer.parseInt(st.nextToken());
            queries[i][1] = Integer.parseInt(st.nextToken());
        }
        solve();
    }

    private static void solve() {
        for(int i=0;i<q;i++) {
            int start = queries[i][0];
            int end = queries[i][1];
            System.out.println(hm.get(end)-hm.get(start)+1);
        }
    }
}