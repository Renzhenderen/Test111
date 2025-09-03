import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            // 特殊情况：只有一个元素
            if (n == 1) {
                System.out.println(0);
                continue;
            }
            
            // 计算原始陡峭值
            long original = calculateSteepness(a);
            long minSteepness = original;
            
            // 枚举所有可能的区间[l, r]
            for (int l = 0; l < n; l++) {
                for (int r = l; r < n; r++) {
                    // 计算对区间[l, r]加1后的陡峭值变化
                    long delta = 0;
                    
                    // 左边界的变化（如果存在）
                    if (l > 0) {
                        // 原来的差值: |a[l] - a[l-1]|
                        // 新的差值: |(a[l] + 1) - a[l-1]| = |a[l] - a[l-1] + 1|
                        long oldDiff = Math.abs(a[l] - a[l-1]);
                        long newDiff = Math.abs(a[l] - a[l-1] + 1);
                        delta += newDiff - oldDiff;
                    }
                    
                    // 右边界的变化（如果存在）
                    if (r < n - 1) {
                        // 原来的差值: |a[r+1] - a[r]|
                        // 新的差值: |a[r+1] - (a[r] + 1)| = |a[r+1] - a[r] - 1|
                        long oldDiff = Math.abs(a[r+1] - a[r]);
                        long newDiff = Math.abs(a[r+1] - a[r] - 1);
                        delta += newDiff - oldDiff;
                    }
                    
                    minSteepness = Math.min(minSteepness, original + delta);
                }
            }
            
            System.out.println(minSteepness);
        }
        
        sc.close();
    }
    
    private static long calculateSteepness(int[] a) {
        long sum = 0;
        for (int i = 1; i < a.length; i++) {
            sum += Math.abs(a[i] - a[i-1]);
        }
        return sum;
    }
}