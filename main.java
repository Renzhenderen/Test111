import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        long x = sc.nextLong();
        
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        
        // 使用优先队列存储场上的敌人，按血量从大到小排序
        PriorityQueue<Long> field = new PriorityQueue<>(Collections.reverseOrder());
        int result = 0;
        
        for (int i = 0; i < n; i++) {
            field.offer(a[i]);
            
            // 如果场上敌人超过上限，需要放入防守点
            while (field.size() > m) {
                // 选择血量最多的敌人放入防守点
                field.poll();
                result++;
                
                // 对场上剩余敌人造成伤害
                List<Long> temp = new ArrayList<>();
                while (!field.isEmpty()) {
                    long hp = field.poll() - x;
                    if (hp > 0) {
                        temp.add(hp);
                    }
                }
                
                // 将存活的敌人放回场上
                for (long hp : temp) {
                    field.offer(hp);
                }
            }
        }
        
        // 处理场上剩余的敌人
        while (!field.isEmpty()) {
            field.poll();
            result++;
            
            // 对场上剩余敌人造成伤害
            List<Long> temp = new ArrayList<>();
            while (!field.isEmpty()) {
                long hp = field.poll() - x;
                if (hp > 0) {
                    temp.add(hp);
                }
            }
            
            // 将存活的敌人放回场上
            for (long hp : temp) {
                field.offer(hp);
            }
        }
        
        System.out.println(result);
        sc.close();
    }
}