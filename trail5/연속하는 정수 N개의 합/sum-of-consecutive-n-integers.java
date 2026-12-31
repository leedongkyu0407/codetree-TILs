import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        solve(n, m, arr);
    }

    private static void solve(int n, int m, int[] arr) {
        int j=0;
        int ans = 0;
        int sum = 0;
        for(int i=0;i<n;i++) {
            sum += arr[i];
            while(sum>m) {
                sum -= arr[j++];
            }

            if(sum==m) {
                ans++;
            }
        }

        System.out.println(ans);
    }
}