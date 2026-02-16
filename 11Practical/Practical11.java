import java.util.HashMap;

public class Practical11 {

    
    public static int[] slowshuffle(int N) {
        int[] shuffled = new int[N + 1];
        boolean[] isNotPresent = new boolean[N + 1];
        
        
        for (int i = 1; i <= N; i++) {
            isNotPresent[i] = true;
        }
        
        int i = 0;
        while (i < N - 1) {  
            int r = 1 + (int)(Math.random() * N);
            
            if (isNotPresent[r]) {
                shuffled[i] = r;
                isNotPresent[r] = false;
                i++;
            }
        }
        
        
        for (int j = 1; j <= N; j++) {
            if (isNotPresent[j]) {
                shuffled[N - 1] = j;
                break;
            }
        }
        
        return shuffled;
    }
    
    
    public static int[] biasedshuffle(int N) {
        int[] shuffled = new int[N + 1];
        
        // Initialize array: shuffled[i] = i
        for (int i = 1; i <= N; i++) {
            shuffled[i] = i;
        }
        
        // Perform N swaps with random indices
        for (int i = 1; i <= N; i++) {
            int r = 1 + (int)(Math.random() * N);
            // Swap shuffled[i] with shuffled[r]
            int temp = shuffled[i];
            shuffled[i] = shuffled[r];
            shuffled[r] = temp;
        }
        
        return shuffled;
    }
    
    
    public static int[] shuffle(int N) {
        int[] B = new int[N];
        
        
        for (int i = 0; i < N; i++) {
            B[i] = i + 1;
        }
        
        
        for (int b = 0; b < N; b++) {
            
            int r = b + (int)(Math.random() * (N - b));
            
            // Swap B[b] with B[r]
            int temp = B[b];
            B[b] = B[r];
            B[r] = temp;
        }
        
        return B;
    }
    
   
    public static void main(String[] args) {
        int N = 3;
        int trials = 60000;
        
        System.out.println("Testing BIASED Shuffle Method (N=" + N + ", " + trials + " trials):");
        System.out.println("========================================================");
        HashMap<String, Integer> biasedCounts = new HashMap<>();
        
        for (int t = 0; t < trials; t++) {
            int[] result = biasedshuffle(N);
            
            String key = "" + result[1] + result[2] + result[3];
            
            if (!biasedCounts.containsKey(key)) {
                biasedCounts.put(key, 1);
            } else {
                biasedCounts.put(key, biasedCounts.get(key) + 1);
            }
        }
        
        
        for (String key : biasedCounts.keySet()) {
            System.out.println(key + ": " + biasedCounts.get(key));
        }
        
        System.out.println("\n");
        System.out.println("Testing UNBIASED Shuffle Method (N=" + N + ", " + trials + " trials):");
        System.out.println("========================================================");
        HashMap<String, Integer> unbiasedCounts = new HashMap<>();
        
        for (int t = 0; t < trials; t++) {
            int[] result = shuffle(N);
            
            String key = "" + result[0] + result[1] + result[2];
            
            if (!unbiasedCounts.containsKey(key)) {
                unbiasedCounts.put(key, 1);
            } else {
                unbiasedCounts.put(key, unbiasedCounts.get(key) + 1);
            }
        }
        
        
        for (String key : unbiasedCounts.keySet()) {
            System.out.println(key + ": " + unbiasedCounts.get(key));
        }
        
        System.out.println("\n");
        System.out.println("Analysis:");
        System.out.println("========================================================");
        System.out.println("Expected count per permutation: " + (trials / 6));
        System.out.println("Unbiased method should have counts close to " + (trials / 6) + " for each permutation.");
        System.out.println("Biased method may have uneven distribution.");
    }
}