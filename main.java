import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 读取n, m, x
        int n = sc.nextInt();
        int m = sc.nextInt();
        int x = sc.nextInt();
        
        // 构建邻接表
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        
        // 读取边
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
        }
        
        // 读取每个关卡的生命值消耗和货币获得
        int[] a = new int[n + 1];
        int[] b = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
        }
        
        // dp[i][j] = {maxCoin, maxLife}
        // i表示节点，j表示剩余生命值
        // maxCoin表示到达节点i且剩余生命值为j时的最大货币
        // maxLife表示在获得maxCoin货币的前提下的最大剩余生命值
        long[][][] dp = new long[n + 1][x + 1][2];
        
        // 初始化
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= x; j++) {
                dp[i][j][0] = -1; // -1表示不可达
                dp[i][j][1] = -1;
            }
        }
        
        // 起点初始化
        dp[1][x][0] = b[1];
        dp[1][x][1] = x;
        
        // 拓扑排序
        int[] indeg = new int[n + 1];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                indeg[v]++;
            }
        }
        
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        
        // 按拓扑序进行DP
        while (!q.isEmpty()) {
            int u = q.poll();
            
            // 遍历u的所有可达状态
            for (int life = 1; life <= x; life++) {
                if (dp[u][life][0] == -1) continue;
                
                long curCoin = dp[u][life][0];
                
                // 转移到相邻节点
                for (int v : adj.get(u)) {
                    // 经过节点v后的生命值
                    int newLife = life - a[v];
                    if (newLife <= 0) continue; // 生命值必须为正
                    
                    // 获得的货币
                    long newCoin = curCoin + b[v];
                    
                    // 更新dp值
                    if (dp[v][newLife][0] == -1 || newCoin > dp[v][newLife][0] ||
                        (newCoin == dp[v][newLife][0] && newLife > dp[v][newLife][1])) {
                        dp[v][newLife][0] = newCoin;
                        dp[v][newLife][1] = newLife;
                    }
                }
            }
            
            // 更新入度
            for (int v : adj.get(u)) {
                indeg[v]--;
                if (indeg[v] == 0) {
                    q.offer(v);
                }
            }
        }
        
        // 找到到达节点n的最优解
        long maxCoin = -1;
        int maxLife = -1;
        
        for (int life = 1; life <= x; life++) {
            if (dp[n][life][0] != -1) {
                if (maxCoin == -1 || dp[n][life][0] > maxCoin ||
                    (dp[n][life][0] == maxCoin && life > maxLife)) {
                    maxCoin = dp[n][life][0];
                    maxLife = life;
                }
            }
        }
        
        if (maxCoin == -1) {
            System.out.println("QAQ");
        } else {
            System.out.println(maxCoin + " " + maxLife);
        }
        
        sc.close();
    }
}