import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        String[] nums = new String[m];
        
        for (int i = 0; i < m; i++) {
            nums[i] = sc.next();
        }
        
        radixSort(nums);
        
        for (int i = 0; i < m; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(nums[i]);
        }
        System.out.println();
        
        sc.close();
    }
    
    static void radixSort(String[] arr) {
        int n = arr.length;
        int digits = 8; // 8位数字
        
        // 从最低位到最高位进行排序
        for (int pos = digits - 1; pos >= 0; pos--) {
            countingSort(arr, pos);
        }
    }
    
    static void countingSort(String[] arr, int pos) {
        int n = arr.length;
        String[] output = new String[n];
        int[] count = new int[10]; // 0-9的计数
        
        // 统计每个数字出现的次数
        for (int i = 0; i < n; i++) {
            int digit = arr[i].charAt(pos) - '0';
            count[digit]++;
        }
        
        // 计算累积和
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        
        // 从后往前遍历，保持稳定性
        for (int i = n - 1; i >= 0; i--) {
            int digit = arr[i].charAt(pos) - '0';
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        
        // 将排序后的结果复制回原数组
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
}