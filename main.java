import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        
        while (T-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            
            int[] cards = new int[2 * n];
            for (int i = 0; i < 2 * n; i++) {
                cards[i] = sc.nextInt();
            }
            
            // Perform k shuffles
            for (int shuffle = 0; shuffle < k; shuffle++) {
                cards = shuffleOnce(cards, n);
            }
            
            // Output the result
            for (int i = 0; i < 2 * n; i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(cards[i]);
            }
            System.out.println();
        }
        
        sc.close();
    }
    
    private static int[] shuffleOnce(int[] cards, int n) {
        int[] result = new int[2 * n];
        
        // Split into two halves
        int[] left = new int[n];
        int[] right = new int[n];
        for (int i = 0; i < n; i++) {
            left[i] = cards[i];
            right[i] = cards[n + i];
        }
        
        // Place cards: right[n-1], left[n-1], right[n-2], left[n-2], ..., right[0], left[0]
        // The first card placed goes to the bottom, so we reverse the final order
        int idx = 0;
        for (int i = 0; i < n; i++) {
            result[idx++] = left[i];
            result[idx++] = right[i];
        }
        
        return result;
    }
}