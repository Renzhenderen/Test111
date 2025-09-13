import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        sc.nextLine();
        String line = sc.nextLine();
        String[] parts = line.split(" ");
        
        int n = parts.length;
        int[] t = new int[n];
        for (int i = 0; i < n; i++) {
            t[i] = Integer.parseInt(parts[i]);
        }
        
        List<Integer> result = new ArrayList<>();
        
        // 遍历每个时间点（从1秒到m秒）
        for (int time = 1; time <= m; time++) {
            // 检查每个定时器是否在当前时间点触发
            for (int i = 0; i < n; i++) {
                if (time % t[i] == 0) {
                    result.add(t[i]);
                }
            }
        }
        
        // 输出结果
        if (!result.isEmpty()) {
            for (int i = 0; i < result.size(); i++) {
                if (i > 0) {
                    System.out.print(" ");
                }
                System.out.print(result.get(i));
            }
            System.out.println();
        }
    }
}