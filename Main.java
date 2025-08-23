import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 读取输入
        long x = sc.nextLong(); // 初始生命值
        long s = sc.nextLong(); // 每关临时生命值
        int n = sc.nextInt();   // 关卡数
        
        long[] a = new long[n]; // 每关失去的生命值
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        
        sc.close();
        
        // 模拟闯关过程
        long hp = x; // 当前生命值
        
        for (int i = 0; i < n; i++) {
            long damage = a[i]; // 本关伤害
            
            // 优先扣除临时生命值
            if (damage <= s) {
                // 临时生命值足够抵挡所有伤害
                // 生命值不变
            } else {
                // 临时生命值不够，需要扣除永久生命值
                long remainDamage = damage - s;
                hp -= remainDamage;
                
                // 检查是否倒下
                if (hp < 1) {
                    System.out.println("NO");
                    System.out.println(i + 1); // 关卡编号从1开始
                    return;
                }
            }
        }
        
        // 成功通关
        System.out.println("YES");
        System.out.println(hp);
    }
}