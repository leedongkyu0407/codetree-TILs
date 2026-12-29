import java.util.*;
import java.io.*;

public class Main {
    private static BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
    private static int n;
    private static int[] nums, countArr;
    
    public static void main(String[] args) throws IOException{
        n = Integer.parseInt(bf.readLine());
        nums = new int[n];

        StringTokenizer st = new StringTokenizer(bf.readLine());
        for(int i=0;i<n;i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }

        countArr = new int[100001];

        int ans = 0;

        int left = 0;
        for(int right=0;right<n;right++) {
            countArr[nums[right]]++;
            while(countArr[nums[right]]>1) {
                countArr[nums[left]]--;
                left++;
            }
            ans = Math.max(ans, right-left+1);
        }
        System.out.println(ans);
    }
}