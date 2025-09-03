import java.util.*;

public class MainImproved {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 读取输入
        int m = sc.nextInt();
        int n = sc.nextInt();
        long k = sc.nextLong();  // 使用long防止溢出
        
        // 处理边界情况：如果任一集合为空，则无法合成
        if (m == 0 || n == 0) {
            System.out.println(0);
            sc.close();
            return;
        }
        
        // 读取攻击型魔法石能量值
        long[] attack = new long[m];
        for (int i = 0; i < m; i++) {
            attack[i] = sc.nextLong();
        }
        
        // 读取防御型魔法石能量值并存入HashSet
        Set<Long> defense = new HashSet<>();
        for (int i = 0; i < n; i++) {
            defense.add(sc.nextLong());
        }
        
        // 计算合成方案数
        long count = 0;  // 使用long防止计数溢出
        for (int i = 0; i < m; i++) {
            long target = k - attack[i];  // 计算需要的防御型魔法石能量值
            if (defense.contains(target)) {
                count++;
            }
        }
        
        System.out.println(count);
        sc.close();
    }
}