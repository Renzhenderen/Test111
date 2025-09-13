import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            
            // Greedy deletion approach
            char[] chars = s.toCharArray();
            boolean[] deleted = new boolean[n];
            
            // Keep deleting until valid
            while (!isValid(chars, deleted, m, k)) {
                // Find the highest value character to delete
                int maxIdx = -1;
                int maxVal = -1;
                
                for (int i = 0; i < n; i++) {
                    if (!deleted[i]) {
                        int val = chars[i] - 'a' + 1;
                        if (val > maxVal) {
                            maxVal = val;
                            maxIdx = i;
                        }
                    }
                }
                
                if (maxIdx != -1) {
                    deleted[maxIdx] = true;
                }
            }
            
            // Build and output result
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (!deleted[i]) {
                    result.append(chars[i]);
                }
            }
            
            System.out.println(result.toString());
        }
        
        sc.close();
    }
    
    static boolean isValid(char[] chars, boolean[] deleted, int m, int k) {
        // Get remaining characters
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < chars.length; i++) {
            if (!deleted[i]) {
                values.add(chars[i] - 'a' + 1);
            }
        }
        
        int n = values.size();
        if (n == 0) return true;
        
        // For small n, check all subsequences
        if (n <= 20) {
            for (int mask = 1; mask < (1 << n); mask++) {
                int count = Integer.bitCount(mask);
                if (count > m) continue;
                
                int sum = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        sum += values.get(i);
                        if (sum > k) return false;
                    }
                }
            }
            return true;
        } else {
            // For large n, use approximation: check sum of m largest values
            List<Integer> sorted = new ArrayList<>(values);
            Collections.sort(sorted, Collections.reverseOrder());
            
            int sum = 0;
            for (int i = 0; i < Math.min(m, sorted.size()); i++) {
                sum += sorted.get(i);
            }
            
            return sum <= k;
        }
    }
}