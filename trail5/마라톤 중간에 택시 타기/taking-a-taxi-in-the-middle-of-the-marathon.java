import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int[] x, y, l, r;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine().trim());
        x = new int[n];
        y = new int[n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            x[i] = Integer.parseInt(st.nextToken());
            y[i] = Integer.parseInt(st.nextToken());
        }

        setting();
        System.out.println(solve());
    }

    private static int solve() {
        int ans = Integer.MAX_VALUE;

        for(int i=1;i<n-1;i++) {
            ans = Math.min(ans, l[i-1]+r[i+1]+calcDist(x[i-1], y[i-1], x[i+1], y[i+1]));
        }

        return ans;
    }

    private static void setting(){
        l = new int[n];
        r = new int[n];
        l[0] = 0;
        r[n-1] = 0;

        for(int i=1;i<n-1;i++) {
            l[i] = l[i-1]+calcDist(x[i], y[i], x[i-1], y[i-1]);
        }

        for(int i=n-2;i>0;i--) {
            r[i] = r[i+1]+calcDist(x[i], y[i], x[i+1], y[i+1]);
        }
    }

    private static int calcDist(int x1, int y1, int x2, int y2) {
        return Math.abs(x1-x2)+Math.abs(y1-y2);
    }
}
