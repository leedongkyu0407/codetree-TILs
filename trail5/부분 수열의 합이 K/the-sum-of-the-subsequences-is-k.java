import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] prefixSum = new int[n+1];
        
        for(int i=1;i<=n;i++) {
            prefixSum[i] = prefixSum[i-1]+arr[i-1];
        }

        int ans = 0;
        for(int i=0;i<=n;i++) {
            for(int j=i+1;j<=n;j++) {
                if(prefixSum[j]-prefixSum[i]==k) {
                    ans++;
                }
            }
        }
        System.out.println(ans);
    }
}