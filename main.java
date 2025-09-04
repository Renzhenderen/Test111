import java.util.*;

public class Main {
    static class Orange {
        int a, b; // 酸度和甜度
        
        Orange(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        
        // 读取酸度数组
        int[] aArray = new int[n];
        for (int i = 0; i < n; i++) {
            aArray[i] = sc.nextInt();
        }
        
        // 读取甜度数组
        int[] bArray = new int[n];
        for (int i = 0; i < n; i++) {
            bArray[i] = sc.nextInt();
        }
        
        // 创建Orange数组
        Orange[] oranges = new Orange[n];
        for (int i = 0; i < n; i++) {
            oranges[i] = new Orange(aArray[i], bArray[i]);
        }
        
        // 排序：甜度降序，甜度相同时酸度升序
        Arrays.sort(oranges, (o1, o2) -> {
            if (o2.b != o1.b) return Integer.compare(o2.b, o1.b);
            return Integer.compare(o1.a, o2.a);
        });
        
        // 计算前k项总和
        long sumA = 0, sumB = 0;
        for (int i = 0; i < k; i++) {
            sumA += oranges[i].a;
            sumB += oranges[i].b;
        }
        
        System.out.println(sumA + " " + sumB);
        sc.close();
    }
}