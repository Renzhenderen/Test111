import java.util.*;

public class ImprovedMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        long k = sc.nextLong();  // Use long to handle larger values
        
        long[] a = new long[m];  // Attack stones
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextLong();
        }
        
        Set<Long> d = new HashSet<>();  // Defense stones
        for (int i = 0; i < n; i++) {
            d.add(sc.nextLong());
        }
        
        long cnt = 0;  // Use long for count in case of large results
        for (long ai : a) {
            long target = k - ai;  // Calculate required defense stone value
            if (d.contains(target)) {
                cnt++;
            }
        }
        
        System.out.println(cnt);
        sc.close();
    }
}