import java.util.*;
import java.io.*;

public class Main {
    private static int n, k, b;
    private static int[] nums;

    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        b = Integer.parseInt(st.nextToken());

        nums = new int[n+1];
        for(int i=0;i<b;i++) {
            int tmp = Integer.parseInt(bf.readLine());
            nums[tmp]=1;
        }    

        int[] prefixSum = new int[n+1];
        for(int i=1;i<=n;i++) {
            prefixSum[i] = prefixSum[i-1]+nums[i];
        }

        int ans = Integer.MAX_VALUE;
        for(int i=k;i<=n;i++) {
            ans =Math.min(ans, prefixSum[i]-prefixSum[i-k]);
        }

        System.out.println(ans);
    }
}