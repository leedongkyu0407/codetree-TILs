import java.util.*;
import java.io.*;

public class Main {
    
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bf.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(bf.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] countArr = new int[100001];

        int left = 0;
        int ans = 0;
        for(int right=0;right<n;right++) {
            countArr[arr[right]]++;
            while(countArr[arr[right]]>1) {
                countArr[arr[left]]--;
                left++;
            }            
            ans = Math.max(ans, right-left+1);
        }

        System.out.println(ans);
    }
}