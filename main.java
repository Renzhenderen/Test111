import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];
            
            // Read morning list
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            // Read evening list
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            
            // Create position map for morning list
            int[] pos = new int[n + 1];
            for (int i = 0; i < n; i++) {
                pos[a[i]] = i;
            }
            
            // Find longest suffix of b that maintains relative order
            int cnt = 1;
            for (int i = n - 2; i >= 0; i--) {
                if (pos[b[i]] < pos[b[i + 1]]) {
                    cnt++;
                } else {
                    break;
                }
            }
            
            // Minimum speeches = n - longest valid suffix
            System.out.println(n - cnt);
        }
        
        sc.close();
    }
}