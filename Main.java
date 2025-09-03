import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        long k = sc.nextLong();  // k可能是较大的值，使用long
        
        // 读取攻击型魔法石能量值
        long[] attack = new long[m];
        for (int i = 0; i < m; i++) {
            attack[i] = sc.nextLong();
        }
        
        // 读取防御型魔法石能量值，使用HashSet提高查找效率
        Set<Long> defense = new HashSet<>();
        for (int i = 0; i < n; i++) {
            defense.add(sc.nextLong());
        }
        
        // 计算合成方案数
        int count = 0;
        for (int i = 0; i < m; i++) {
            long target = k - attack[i];  // 需要的防御型魔法石能量值
            if (defense.contains(target)) {
                count++;
            }
        }
        
        System.out.println(count);
        sc.close();
    }
}