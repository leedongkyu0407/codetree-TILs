import java.io.*;
import java.util.*;

public class Main {
    static int n, min, max;
    static int[] x1, x2;
    static int[] result = new int[200001];
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine().trim());
        min = Integer.MAX_VALUE;
        max = Integer.MIN_VALUE;

        x1 = new int[n];
        x2 = new int[n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            x1[i] = Integer.parseInt(st.nextToken());
            x2[i] = Integer.parseInt(st.nextToken());

            min = Math.min(min, x1[i]);
            max = Math.max(max, x2[i]);
        }

        System.out.println(solve());
    }

    private static int solve() {
        for(int i=0;i<n;i++) {
            result[x1[i]] += 1;
            result[x2[i]] -= 1;
        }

        int ans = 0;
        int tmp = 0;
        for(int i=min;i<=max;i++) {
            tmp += result[i];
            ans = Math.max(ans, tmp);
        }

        return ans;
    }
}