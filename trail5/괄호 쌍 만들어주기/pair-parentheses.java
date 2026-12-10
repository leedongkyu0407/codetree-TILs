import java.io.*;
import java.util.*;

public class Main {
    static String A;
    static long[] ar;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        A = br.readLine().trim();

        ar = new long[A.length()];
        System.out.println(solve());
    }

    private static long solve() {
        long cnt = 0;
        long tmp = 1;
        for(int i=A.length()-1;i>=0;i--) {
            if(A.charAt(i)==')') {
                cnt++;
                if(cnt == 2) {
                    ar[i+1] = tmp++;
                    cnt--;
                }
            } else {
                cnt = 0;
            }
        }

        for(int i=A.length()-2;i>=0;i--) {
            if(ar[i]==0) {
                ar[i] = ar[i+1];
            }
        }

        long ans = 0;
        cnt = 0;
        for(int i=0;i<A.length();i++) {
            if(A.charAt(i)=='(') {
                cnt++;
                if(cnt==2) {
                    ans += ar[i];
                    cnt--;
                }
            } else {
                cnt = 0;
            }
        }

        return ans;
    }
}