import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] a = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) a[i] = Integer.parseInt(st.nextToken());

        Set<Integer> window = new HashSet<>();
        int left = 0, ans = 0;
        for (int right = 0; right < n; right++) {
            // a[right]가 창 안에 이미 있으면, 없어질 때까지 left를 줄인다
            while (window.contains(a[right])) {
                window.remove(a[left++]);
            }
            window.add(a[right]);
            ans = Math.max(ans, right - left + 1);
        }
        System.out.println(ans);
    }
}