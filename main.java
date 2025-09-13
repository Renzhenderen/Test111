import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        Set<String> stars = new HashSet<>();
        
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            // 将坐标转换为字符串作为唯一标识
            stars.add(x + "," + y);
        }
        
        System.out.println(stars.size());
        
        sc.close();
    }
}