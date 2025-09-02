import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int k = sc.nextInt();
        
        int[] a = new int[m];
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }
        
        Set<Integer> d = new HashSet<>();
        for (int i = 0; i < n; i++) {
            d.add(sc.nextInt());
        }
        
        int cnt = 0;
        for (int i = 0; i < m; i++) {
            if (d.contains(k - a[i])) {
                cnt++;
            }
        }
        
        System.out.println(cnt);
        sc.close();
    }
}