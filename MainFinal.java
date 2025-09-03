import java.util.*;

public class MainFinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 读取输入
        int m = sc.nextInt();
        int n = sc.nextInt();
        long k = sc.nextLong();  // 使用long类型防止整数溢出
        
        // 边界情况处理：如果任一集合为空，则无法合成
        if (m == 0 || n == 0) {
            System.out.println(0);
            sc.close();
            return;
        }
        
        // 读取攻击型魔法石能量值
        long[] attack = new long[m];
        for (int i = 0; i < m; i++) {
            attack[i] = sc.nextLong();  // 使用nextLong()读取可能的大数值
        }
        
        // 读取防御型魔法石能量值并存入HashSet以提高查找效率
        // HashSet的contains()方法时间复杂度为O(1)
        Set<Long> defense = new HashSet<>();
        for (int i = 0; i < n; i++) {
            defense.add(sc.nextLong());
        }
        
        // 计算合成方案数
        long count = 0;  // 使用long防止计数溢出（虽然最多10000*10000不会溢出int，但为了安全）
        
        // 遍历每个攻击型魔法石
        for (int i = 0; i < m; i++) {
            // 计算需要的防御型魔法石能量值
            // k = attack[i] + defense[j]
            // 所以 defense[j] = k - attack[i]
            long targetDefense = k - attack[i];
            
            // 检查是否存在对应的防御型魔法石
            if (defense.contains(targetDefense)) {
                count++;
            }
        }
        
        System.out.println(count);
        sc.close();
    }
}