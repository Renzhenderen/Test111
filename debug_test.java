import java.util.*;

public class debug_test {
    public static void main(String[] args) {
        // 测试用例2
        System.out.println("测试用例2：");
        long k2 = 1000000000L;
        long[] attack2 = {999999999L, 500000000L, 1L};
        Set<Long> defense2 = new HashSet<>(Arrays.asList(1L, 500000000L, 999999999L));
        
        int count2 = 0;
        for (long a : attack2) {
            long target = k2 - a;
            System.out.println("攻击石 " + a + " 需要防御石 " + target + " -> " + defense2.contains(target));
            if (defense2.contains(target)) {
                count2++;
            }
        }
        System.out.println("总方案数: " + count2);
        System.out.println();
        
        // 测试用例3
        System.out.println("测试用例3：");
        long k3 = -10L;
        long[] attack3 = {-5L, -3L, -8L};
        Set<Long> defense3 = new HashSet<>(Arrays.asList(-2L, -7L, -5L));
        
        int count3 = 0;
        for (long a : attack3) {
            long target = k3 - a;
            System.out.println("攻击石 " + a + " 需要防御石 " + target + " -> " + defense3.contains(target));
            if (defense3.contains(target)) {
                count3++;
            }
        }
        System.out.println("总方案数: " + count3);
    }
}