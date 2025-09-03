import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        long[] a = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(st.nextToken());
        }
        
        // 计算前缀和
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + a[i];
        }
        
        long total = pre[n];
        // 二分查找的范围：最小值是数组最大元素，最大值是总和
        long maxElement = 0;
        for (int i = 0; i < n; i++) {
            maxElement = Math.max(maxElement, a[i]);
        }
        
        long left = maxElement, right = total;
        long ans = total;
        
        // 二分查找答案
        while (left <= right) {
            long mid = (left + right) / 2;
            if (canSplit(pre, n, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        
        System.out.println(ans);
    }
    
    // 判断是否能将数组分成3块，使得每块和都不超过maxSum
    private static boolean canSplit(long[] pre, int n, long maxSum) {
        // 枚举第一个分割点i（第一块是[0...i]）
        for (int i = 0; i < n - 2; i++) {
            long sum1 = pre[i + 1];
            if (sum1 > maxSum) continue;
            
            // 枚举第二个分割点j（第二块是[i+1...j]）
            for (int j = i + 1; j < n - 1; j++) {
                long sum2 = pre[j + 1] - pre[i + 1];
                if (sum2 > maxSum) continue;
                
                // 第三块是[j+1...n-1]
                long sum3 = pre[n] - pre[j + 1];
                if (sum3 <= maxSum) {
                    return true;
                }
            }
        }
        return false;
    }
}