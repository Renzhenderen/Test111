import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        
        // 计算1到n中m的倍数个数
        long cnt = n / m;
        
        // 总数减去m的倍数个数
        long ans = n - cnt;
        
        // 如果n本身是m的倍数，需要加回1
        if (n % m == 0) {
            ans++;
        }
        
        System.out.println(ans);
        sc.close();
    }
}