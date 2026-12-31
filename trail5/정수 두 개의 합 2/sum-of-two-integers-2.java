import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(bf.readLine());
        }
        solve(n, k, arr);
    }

    private static void solve(int n, int k, int[] arr) {
        Arrays.sort(arr);
        int s=0;
        int e=n-1;
        long ans = 0;
        while(s<e) {
            if(arr[s]+arr[e]<=k) {
                ans += (e-s);
                s++;
            } else {
                e--;
            }
        }

        System.out.println(ans);
    }
}

