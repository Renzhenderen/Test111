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
            
            // 计算原始陡峭值
            long original = calculateSteepness(a);
            long minSteepness = original;
            
            // 特殊情况：如果数组只有一个元素，陡峭值始终为0
            if (n == 1) {
                System.out.println(0);
                continue;
            }
            
            // 枚举所有可能的区间[l, r]，包括不进行任何操作的情况
            for (int l = 0; l < n; l++) {
                for (int r = l; r < n; r++) {
                    // 计算对区间[l, r]加1后的陡峭值变化
                    long delta = 0;
                    
                    // 重要观察：区间内部的元素之间的差值不变
                    // 只有边界处的差值会改变
                    
                    // 左边界的变化：a[l-1]和a[l]的差值变化
                    if (l > 0) {
                        // 原差值：|a[l] - a[l-1]|
                        // 新差值：|(a[l]+1) - a[l-1]|
                        long oldDiff = Math.abs(a[l] - a[l-1]);
                        long newDiff = Math.abs((a[l] + 1) - a[l-1]);
                        delta += newDiff - oldDiff;
                    }
                    
                    // 右边界的变化：a[r]和a[r+1]的差值变化
                    if (r < n - 1) {
                        // 原差值：|a[r+1] - a[r]|
                        // 新差值：|a[r+1] - (a[r]+1)|
                        long oldDiff = Math.abs(a[r+1] - a[r]);
                        long newDiff = Math.abs(a[r+1] - (a[r] + 1));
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