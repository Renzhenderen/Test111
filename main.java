import java.util.*;

public class main {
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
            long originalSum = 0;
            for (int i = 0; i < n - 1; i++) {
                originalSum += Math.abs(a[i + 1] - a[i]);
            }
            
            long minSum = originalSum;
            
            // 枚举所有可能的区间[l, r]
            for (int l = 0; l < n; l++) {
                for (int r = l; r < n; r++) {
                    long newSum = originalSum;
                    
                    // 计算区间[l, r]内元素都加1后的影响
                    // 左边界影响
                    if (l > 0) {
                        // 原来的差值
                        long oldDiff = Math.abs(a[l] - a[l - 1]);
                        // 新的差值（a[l]加1后）
                        long newDiff = Math.abs((a[l] + 1) - a[l - 1]);
                        newSum = newSum - oldDiff + newDiff;
                    }
                    
                    // 右边界影响
                    if (r < n - 1) {
                        // 原来的差值
                        long oldDiff = Math.abs(a[r + 1] - a[r]);
                        // 新的差值（a[r]加1后）
                        long newDiff = Math.abs(a[r + 1] - (a[r] + 1));
                        newSum = newSum - oldDiff + newDiff;
                    }
                    
                    minSum = Math.min(minSum, newSum);
                }
            }
            
            System.out.println(minSum);
        }
        
        sc.close();
    }
}