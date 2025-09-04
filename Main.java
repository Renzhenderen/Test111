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
        
        Orange[] oranges = new Orange[n];
        for (int i = 0; i < n; i++) {
            oranges[i] = new Orange(0, 0);
        }
        
        // 读取酸度
        for (int i = 0; i < n; i++) {
            oranges[i].a = sc.nextInt();
        }
        
        // 读取甜度
        for (int i = 0; i < n; i++) {
            oranges[i].b = sc.nextInt();
        }
        
        // 排序：甜度降序，甜度相同时酸度升序
        Arrays.sort(oranges, new Comparator<Orange>() {
            @Override
            public int compare(Orange o1, Orange o2) {
                if (o1.b != o2.b) {
                    return Integer.compare(o2.b, o1.b); // 甜度降序
                }
                return Integer.compare(o1.a, o2.a); // 酸度升序
            }
        });
        
        long totalA = 0, totalB = 0;
        for (int i = 0; i < k; i++) {
            totalA += oranges[i].a;
            totalB += oranges[i].b;
        }
        
        System.out.println(totalA + " " + totalB);
        sc.close();
    }
}