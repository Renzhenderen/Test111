import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        
        final int MOD = 1000000007;
        
        if (n == 1) {
            System.out.println(9);
            return;
        }
        
        // dp[i][0]: 长度为i，最后一个不是1的可靠序列数
        // dp[i][1]: 长度为i，最后一个是1的可靠序列数  
        // dp[i][2]: 长度为i，倒数第二个是1，最后一个不是1的可靠序列数
        long[][] dp = new long[n + 1][3];
        
        // 初始化
        dp[1][0] = 8;  // 第一个位置放2-9
        dp[1][1] = 1;  // 第一个位置放1
        dp[1][2] = 0;  // 长度为1时不存在倒数第二个
        
        for (int i = 2; i <= n; i++) {
            // 最后一个不是1：前一个不是1或倒数第二个是1，当前放2-9
            dp[i][0] = (dp[i-1][0] * 8 + dp[i-1][2] * 8) % MOD;
            
            // 最后一个是1：只有前一个不是1时才能放1
            dp[i][1] = dp[i-1][0];
            
            // 倒数第二个是1，最后一个不是1：前一个是1，当前放2-9
            dp[i][2] = dp[i-1][1] * 8 % MOD;
        }
        
        // 答案是所有可靠序列的总和
        long ans = (dp[n][0] + dp[n][1] + dp[n][2]) % MOD;
        System.out.println(ans);
    }
}