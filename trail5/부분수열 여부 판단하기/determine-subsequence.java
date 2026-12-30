import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[] A = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        int[] B = new int[m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }

        if(check(A, B, n, m)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    private static boolean check(int[] A, int[] B, int n, int m) {
        int i=0;
        for(int j=0;j<m;j++) {
            
            while(i<n && A[i]!=B[j]) {
                i++;
            }

            if(i==n) {
                return false;
            } else {
                i++;
            }
        }

        return true;
    }
}