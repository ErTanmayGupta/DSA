import java.util.*;
public class Q486Solution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(predictTheWinner(nums));
    }

    public static boolean predictTheWinner(int[] nums) {
        boolean ans = predicter(nums , 0 , nums.length - 1) >= 0;

        return ans;
    }

    private static int predicter(int[] nums , int left , int right){
        if(left == right){
            return nums[left];
        }

        int takeLeft = nums[left] - predicter(nums, left + 1, right);
        int takeRight = nums[right] - predicter(nums, left, right - 1);

        return Math.max(takeLeft , takeRight);
    }
}