import java.util.*;
public class Q462Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(minMoves2(nums));
    }

    public static int minMoves2(int[] nums) {
        Arrays.sort(nums);

        int moves = 0; 
        int median = nums[nums.length / 2];

        for(int i = 0; i < nums.length; i++){
            moves += Math.abs(nums[i] - median);
        }

        return moves;
    }
}