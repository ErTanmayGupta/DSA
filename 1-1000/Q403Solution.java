import java.util.*;

public class Q403Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] stones = new int[n];
        for(int i = 0; i < n; i++){
            stones[i] = sc.nextInt();
        }

        System.out.println(canCross(stones));
    }

    public static boolean canCross(int[] stones) {
        if (stones[1] != 1) {
            return false;
        }
        
        HashSet<Integer> stoneSet = new HashSet<>();
        for (int s : stones) {
            stoneSet.add(s);
        }
        
        int target = stones[stones.length - 1];
        HashMap<String, Boolean> memo = new HashMap<>();
        return dfs(1, 1, target, stoneSet, memo);
    }
    
    public static boolean dfs(int currentPos, int jumpSize, int target, HashSet<Integer> stoneSet, HashMap<String, Boolean> memo) {
        if (currentPos == target) {
            return true;
        }
        
        String key = currentPos + "," + jumpSize;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        
        for (int nextJump = jumpSize - 1; nextJump <= jumpSize + 1; nextJump++) {
            if (nextJump > 0) {
                int nextPos = currentPos + nextJump;
                if (stoneSet.contains(nextPos)) {
                    if (dfs(nextPos, nextJump, target, stoneSet, memo)) {
                        memo.put(key, true);
                        return true;
                    }
                }
            }
        }
        
        memo.put(key, false);
        return false;
    }
}
